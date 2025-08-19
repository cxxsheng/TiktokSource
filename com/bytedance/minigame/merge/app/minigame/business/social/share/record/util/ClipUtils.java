package com.bytedance.minigame.merge.app.minigame.business.social.share.record.util;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.builder.DefaultMp4Builder;
import com.googlecode.mp4parser.authoring.container.mp4.MovieCreator;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes41.dex */
public class ClipUtils {

    /* loaded from: classes30.dex */
    public static class ClipParams {
        public long endSample;
        public double endTime;
        public long startSample;
        public double startTime;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startTime:");
            sb.append(this.startTime);
            sb.append(",endTime:");
            sb.append(this.endTime);
            sb.append(",startSample:");
            sb.append(this.startSample);
            sb.append(",endSample:");
            sb.append(this.endTime);
            sb.append("\n");
            return StringBuilderCache.release(sb);
        }
    }

    public static double correctTimeToSyncSample(Track track, double d, boolean z) {
        int length = track.getSyncSamples().length;
        double[] dArr = new double[length];
        long j = 0;
        double d2 = 0.0d;
        int i = 0;
        double timescale = 0.0d;
        for (int i2 = 0; i2 < track.getSampleDurations().length; i2++) {
            long j2 = track.getSampleDurations()[i2];
            j++;
            if (Arrays.binarySearch(track.getSyncSamples(), j) >= 0) {
                dArr[Arrays.binarySearch(track.getSyncSamples(), j)] = timescale;
            }
            timescale += j2 / track.getTrackMetaData().getTimescale();
        }
        while (i < length) {
            double d3 = dArr[i];
            if (d3 > d) {
                if (z) {
                    return d3;
                }
                return d2;
            }
            i++;
            d2 = d3;
        }
        return dArr[length - 1];
    }

    public static String clip(String str, String str2, List<ClipParams> list) throws IOException {
        File file;
        Movie movieBuild = MovieCreator.build(str);
        List<Track> tracks = movieBuild.getTracks();
        movieBuild.setTracks(new LinkedList());
        boolean z = false;
        for (Track track : tracks) {
            if (track.getSyncSamples() != null && track.getSyncSamples().length > 0) {
                if (z) {
                    AppBrandLogger.e("ClipUtils", "The startTime has already been corrected by another track with SyncSample. Not Supported.");
                    return null;
                }
                for (ClipParams clipParams : list) {
                    clipParams.startTime = correctTimeToSyncSample(track, clipParams.startTime, false);
                    clipParams.endTime = correctTimeToSyncSample(track, clipParams.endTime, true);
                }
                z = true;
            }
        }
        for (Track track2 : tracks) {
            long j = 0;
            double timescale = 0.0d;
            double d = -1.0d;
            int i = 0;
            while (i < track2.getSampleDurations().length) {
                long j2 = track2.getSampleDurations()[i];
                for (ClipParams clipParams2 : list) {
                    if (timescale > d && timescale <= clipParams2.startTime) {
                        clipParams2.startSample = j;
                    }
                    if (timescale > d && timescale <= clipParams2.endTime) {
                        clipParams2.endSample = j;
                    }
                }
                j++;
                i++;
                d = timescale;
                timescale = (j2 / track2.getTrackMetaData().getTimescale()) + timescale;
            }
            ArrayList arrayList = new ArrayList(list.size());
            for (ClipParams clipParams3 : list) {
                arrayList.add(new ClippedTrack(track2, clipParams3.startSample, clipParams3.endSample));
            }
            movieBuild.addTrack(new NewAppendTrack((Track[]) arrayList.toArray(new ClippedTrack[arrayList.size()])));
        }
        Container containerBuild = new DefaultMp4Builder().build(movieBuild);
        if (!TextUtils.isEmpty(str2)) {
            file = new File(str2);
        } else {
            file = new File(new File(str).getParent(), "merged.mp4");
        }
        if (!file.exists()) {
            file.createNewFile();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(fileOutputStream);
        containerBuild.writeContainer(fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel);
        fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
        fileOutputStream.close();
        return file.getAbsolutePath();
    }
}
