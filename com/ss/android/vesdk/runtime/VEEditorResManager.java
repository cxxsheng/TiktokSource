package com.ss.android.vesdk.runtime;

import X.C1101260eef;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes30.dex */
public class VEEditorResManager {
    public String[] mAudioPaths;
    public String mComposedVideoPath;
    public String mCropedAudioPath;
    public String mCropedVideoPath;
    public int mOriginalSoundTrackIndex;
    public int mOriginalSoundTrackType;
    public boolean mReverseAudioDone;
    public String[] mReverseAudioPaths;
    public ArrayList<String> mReverseCacheFiles = new ArrayList<>();
    public boolean mReverseDone;
    public String[] mReverseVideoPath;
    public int mTimeMode;
    public String[] mTransitions;
    public String[] mVideoPaths;
    public String mWorkSpace;

    public String getWorkspace() {
        return this.mWorkSpace;
    }

    public void clearReverseCacheFiles() {
        ArrayList<String> arrayList = this.mReverseCacheFiles;
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<String> it = this.mReverseCacheFiles.iterator();
            while (it.hasNext()) {
                File file = new File(it.next());
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            }
        }
    }

    public String genComposedVideoPath() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1101260eef.LIZIZ(this.mWorkSpace, "compose"));
        sb.append(File.separator);
        sb.append(System.currentTimeMillis());
        sb.append("_");
        sb.append("composed");
        sb.append(".mp4");
        return StringBuilderCache.release(sb);
    }

    public VEEditorResManager(String str) {
        this.mWorkSpace = str;
    }

    public String genReverseVideoPath(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1101260eef.LIZIZ(this.mWorkSpace, "concat"));
        sb.append(File.separator);
        sb.append(str);
        sb.append("_");
        sb.append("reverse");
        sb.append(".mp4");
        String strRelease = StringBuilderCache.release(sb);
        this.mReverseCacheFiles.add(strRelease);
        return strRelease;
    }

    public String genSeqAudioPath(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1101260eef.LIZIZ(this.mWorkSpace, "concat"));
        sb.append(File.separator);
        sb.append(str);
        sb.append("_");
        sb.append("reverse");
        sb.append(".wav");
        String strRelease = StringBuilderCache.release(sb);
        this.mReverseCacheFiles.add(strRelease);
        return strRelease;
    }
}
