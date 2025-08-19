package com.ss.android.ugc.playerkit.videoview.urlselector;

import X.C20041513Na;
import com.ss.android.ugc.playerkit.videoview.urlselector.Input;
import com.ss.android.ugc.playerkit.videoview.urlselector.Output;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;

/* loaded from: classes36.dex */
public interface VideoUrlHook {
    public static final C20041513Na S1 = new VideoUrlHook() { // from class: X.13Na
        @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
        public final /* synthetic */ boolean LIZIZ() {
            return VideoUrlHook.CC.$default$isEnableOnRetry(this);
        }

        @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
        public final String getName() {
            return "DefaultVideoUrlHook";
        }

        @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
        public final boolean hookBeforeSelect() {
            return false;
        }

        @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
        public final /* synthetic */ boolean isValid() {
            return VideoUrlHook.CC.$default$isValid(this);
        }

        @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
        public final Output process(VideoUrlHook.Chain chain) {
            Input input = chain.input();
            String[] strArr = input.LIZJ;
            if (strArr.length == 0) {
                return null;
            }
            return new Output(strArr[0], this, input);
        }
    };

    /* renamed from: com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean $default$hookBeforeSelect(VideoUrlHook videoUrlHook) {
            return true;
        }

        public static boolean $default$isEnableOnRetry(VideoUrlHook videoUrlHook) {
            return false;
        }

        public static boolean $default$isValid(VideoUrlHook videoUrlHook) {
            return true;
        }
    }

    /* loaded from: classes22.dex */
    public interface Chain {
        Input input();

        Output proceed(Input input);
    }

    boolean LIZIZ();

    String getName();

    boolean hookBeforeSelect();

    boolean isValid();

    Output process(Chain chain);
}
