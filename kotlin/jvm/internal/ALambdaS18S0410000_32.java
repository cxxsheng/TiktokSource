package kotlin.jvm.internal;

import X.InterfaceC1627490sLQ;
import android.animation.Animator;
import android.text.Editable;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.IconServiceImpl;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmoji;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS18S0410000_32 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S0410000_32 aLambdaS18S0410000_32, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS18S0410000_32.z4) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((FrameLayout) aLambdaS18S0410000_32.l0, ((InterfaceC1627490sLQ) aLambdaS18S0410000_32.l1).getView());
        }
        IconServiceImpl iconServiceImpl = (IconServiceImpl) aLambdaS18S0410000_32.l3;
        Disposable disposable = (Disposable) aLambdaS18S0410000_32.l2;
        iconServiceImpl.getClass();
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        iconServiceImpl.e.delete(disposable);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0123 A[EDGE_INSN: B:72:0x0123->B:42:0x0123 BREAK  A[LOOP:2: B:27:0x00e2->B:40:0x0119], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS18S0410000_32 r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS18S0410000_32.invoke$1(kotlin.jvm.internal.ALambdaS18S0410000_32, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S0410000_32(ContentSectionProvider contentSectionProvider, FusionEmoji fusionEmoji, boolean z, ContentSectionProvider.ContentSectionController contentSectionController, Editable editable, int i) {
        super(1);
        this.$t = i;
        this.l2 = contentSectionProvider;
        this.l1 = fusionEmoji;
        this.z4 = z;
        this.l3 = contentSectionController;
        this.l0 = editable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS18S0410000_32(boolean z, boolean z2, FrameLayout frameLayout, InterfaceC1627490sLQ interfaceC1627490sLQ, IconServiceImpl<STATE> iconServiceImpl, Disposable disposable) {
        super(1);
        this.$t = disposable;
        this.z4 = z;
        this.l0 = z2;
        this.l1 = frameLayout;
        this.l3 = interfaceC1627490sLQ;
        this.l2 = iconServiceImpl;
    }
}
