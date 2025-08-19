package com.mp4parser.streaming.rawformats;

import com.GlobalProxyLancet;
import com.googlecode.mp4parser.FileDataSourceImpl;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.tracks.h264.H264TrackImpl;
import com.mp4parser.streaming.AbstractStreamingTrack;
import com.mp4parser.streaming.MultiTrackFragmentedMp4Writer;
import com.mp4parser.streaming.SampleExtension;
import com.mp4parser.streaming.StreamingSample;
import com.mp4parser.streaming.StreamingTrack;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;

/* loaded from: classes41.dex */
public class H264TrackAdapter extends AbstractStreamingTrack {
    public H264TrackImpl h264Track;

    @Override // com.mp4parser.streaming.StreamingTrack
    public String getHandler() {
        return this.h264Track.getHandler();
    }

    @Override // com.mp4parser.streaming.StreamingTrack
    public String getLanguage() {
        return this.h264Track.getTrackMetaData().getLanguage();
    }

    @Override // com.mp4parser.streaming.StreamingTrack
    public long getTimescale() {
        return this.h264Track.getTrackMetaData().getTimescale();
    }

    public void parse() throws InterruptedException {
        List<Sample> samples = this.h264Track.getSamples();
        for (int i = 0; i < samples.size(); i++) {
            System.err.println("Jo! " + i + " of " + samples.size());
            final long j = this.h264Track.getSampleDurations()[i];
            final Sample sample = samples.get(i);
            this.samples.put(new StreamingSample() { // from class: com.mp4parser.streaming.rawformats.H264TrackAdapter.2
                @Override // com.mp4parser.streaming.StreamingSample
                public SampleExtension[] getExtensions() {
                    return new SampleExtension[0];
                }

                @Override // com.mp4parser.streaming.StreamingSample
                public long getDuration() {
                    return j;
                }

                @Override // com.mp4parser.streaming.StreamingSample
                public ByteBuffer getContent() {
                    return sample.asByteBuffer().duplicate();
                }
            });
        }
        System.err.println("Jo!");
    }

    public H264TrackAdapter(H264TrackImpl h264TrackImpl) {
        this.h264Track = h264TrackImpl;
        this.samples = new ArrayBlockingQueue(100, true);
        ThreadMethodProxy.start(new TransmitThread() { // from class: com.mp4parser.streaming.rawformats.H264TrackAdapter.1
            public CallbackRunnable _d_p;

            @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    com_mp4parser_streaming_rawformats_H264TrackAdapter$1_fork_by_async_run();
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }

            public void com_mp4parser_streaming_rawformats_H264TrackAdapter$1_fork_by_async_run() {
                try {
                    H264TrackAdapter.this.parse();
                } catch (InterruptedException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
        this.stsd = h264TrackImpl.getSampleDescriptionBox();
    }

    public static void main(String[] strArr) {
        new MultiTrackFragmentedMp4Writer(new StreamingTrack[]{new H264TrackAdapter(new H264TrackImpl(new FileDataSourceImpl("c:\\content\\big_buck_bunny_1080p_h264-2min.h264")))}, new FileOutputStream("output.mp4")).write();
    }
}
