package com.ss.android.ugc.playerkit.feedback;

import X.C0KUX;
import X.C659570PnE;
import X.InterfaceC373150EdK;
import android.net.Uri;
import android.widget.ImageView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public interface IFeedbackController {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final IFeedbackController$Companion$DEF$1 LIZIZ = new IFeedbackController() { // from class: com.ss.android.ugc.playerkit.feedback.IFeedbackController$Companion$DEF$1
            @Override // com.ss.android.ugc.playerkit.feedback.IFeedbackController
            public final void release() {
            }

            @Override // com.ss.android.ugc.playerkit.feedback.IFeedbackController
            public final void submit(String str, String str2, String str3, List<C0KUX> list, InterfaceC373150EdK<Integer> interfaceC373150EdK) {
            }

            @Override // com.ss.android.ugc.playerkit.feedback.IFeedbackController
            public final void loadPlayHistories(int i, InterfaceC373150EdK<List<C659570PnE>> callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
            }

            @Override // com.ss.android.ugc.playerkit.feedback.IFeedbackController
            public final void loadImageInto(Uri uri, ImageView imageView) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(imageView, "imageView");
            }

            @Override // com.ss.android.ugc.playerkit.feedback.IFeedbackController
            public final void uploadImage(Uri uri, InterfaceC373150EdK<C0KUX> callback) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(callback, "callback");
            }

            @Override // com.ss.android.ugc.playerkit.feedback.IFeedbackController
            public final void loadImageInto(String url, ImageView imageView) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(imageView, "imageView");
            }
        };
    }

    void loadImageInto(Uri uri, ImageView imageView);

    void loadImageInto(String str, ImageView imageView);

    void loadPlayHistories(int i, InterfaceC373150EdK<List<C659570PnE>> interfaceC373150EdK);

    void release();

    void submit(String str, String str2, String str3, List<C0KUX> list, InterfaceC373150EdK<Integer> interfaceC373150EdK);

    void uploadImage(Uri uri, InterfaceC373150EdK<C0KUX> interfaceC373150EdK);

    /* renamed from: com.ss.android.ugc.playerkit.feedback.IFeedbackController$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static IFeedbackController getDEF() {
            IFeedbackController.LIZ.getClass();
            return Companion.LIZIZ;
        }
    }
}
