package kotlin.jvm.internal;

import X.C0M23;
import X.C1744750vOY;
import X.C1745420vPd;
import X.C558560Loh;
import Y.ACallableS25S0110000_13;
import Y.ACallableS400S0100000_13;
import bolts.Task;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.viewholder.IMMediaEditBaseHolder;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline.IInlineManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPicUploadOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public class ALambdaS126S0110000_13 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS126S0110000_13 aLambdaS126S0110000_13) {
        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA_ALBUM, "gestureLayout?.animateDisappear finish", null);
        C0M23 c0m23 = ((IMMediaEditBaseHolder) aLambdaS126S0110000_13.l0).f;
        if (c0m23 != null) {
            c0m23.kQ(aLambdaS126S0110000_13.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS126S0110000_13 aLambdaS126S0110000_13) {
        Task.callInBackground(new ACallableS25S0110000_13(aLambdaS126S0110000_13.l0, aLambdaS126S0110000_13.z1, 4));
        Object obj = aLambdaS126S0110000_13.l0;
        MediaHelper mediaHelper = MediaHelper.INSTANCE;
        String availableUploadPath = mediaHelper.getAvailableUploadPath(obj, 8);
        boolean z = true;
        if (obj instanceof PhotoParam) {
            C1744750vOY.LJFF().LJIIIIZZ(availableUploadPath, !ImPicUploadOptExperiment.LIZ());
        }
        if (obj instanceof MediaModel) {
            MediaModel mediaModel = (MediaModel) obj;
            if (mediaModel.isImage()) {
                C1744750vOY c1744750vOYLJFF = C1744750vOY.LJFF();
                if (mediaModel.isGif() || ImPicUploadOptExperiment.LIZ()) {
                    z = false;
                }
                c1744750vOYLJFF.LJIIIIZZ(availableUploadPath, z);
            }
            if (C558560Loh.LIZ() && mediaModel.isImage() && C1745420vPd.LJIJI(mediaModel.getWidth(), mediaModel.getHeight())) {
                Task.callInBackground(new ACallableS400S0100000_13(obj, 13));
            }
        }
        Task.call(new ACallableS400S0100000_13(aLambdaS126S0110000_13.l0, 14), ThreadPoolHelper.getScheduledExecutor());
        Object obj2 = aLambdaS126S0110000_13.l0;
        String availableUploadPath2 = mediaHelper.getAvailableUploadPath(obj2, 8);
        if (availableUploadPath2 != null) {
            if (obj2 instanceof PhotoParam) {
                IInlineManager.LIZ.getClass();
                IInlineManager.Companion.LIZIZ.getValue().LIZIZ(availableUploadPath2, "preload_early", null);
            } else {
                boolean z2 = obj2 instanceof MediaModel;
                if (z2 && ((MediaModel) obj2).isImage()) {
                    IInlineManager.LIZ.getClass();
                    IInlineManager.Companion.LIZIZ.getValue().LIZIZ(availableUploadPath2, "preload_early", null);
                } else if (obj2 instanceof VideoParam) {
                    IInlineManager.LIZ.getClass();
                    IInlineManager.Companion.LIZ().LIZIZ(availableUploadPath2, "preload_early", null);
                } else if (z2 && ((MediaModel) obj2).isVideo()) {
                    IInlineManager.LIZ.getClass();
                    IInlineManager.Companion.LIZ().LIZIZ(availableUploadPath2, "preload_early", null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS126S0110000_13(Object obj, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS126S0110000_13(IMMediaEditBaseHolder iMMediaEditBaseHolder, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMMediaEditBaseHolder;
        this.z1 = z;
    }
}
