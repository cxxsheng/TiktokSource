package kotlin.jvm.internal;

import X.InterfaceC1035470cwY;
import Y.ACListenerS61S0100000_24;
import android.content.DialogInterface;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.InputPanelGroupChatView;
import com.ss.android.ugc.aweme.comment.ui.CommentInputFragment;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes18.dex */
public class ALambdaS166S0110000_24 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS166S0110000_24(InputPanelGroupChatView inputPanelGroupChatView, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = inputPanelGroupChatView;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS166S0110000_24(boolean z, CommentInputFragment commentInputFragment, int i) {
        super(2);
        this.$t = i;
        this.z1 = z;
        this.l0 = commentInputFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS166S0110000_24 aLambdaS166S0110000_24, Object obj, Object obj2) {
        DialogInterface dialogInterface = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        ((InputPanelGroupChatView) aLambdaS166S0110000_24.l0).D1(aLambdaS166S0110000_24.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS166S0110000_24 aLambdaS166S0110000_24, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        InterfaceC1035470cwY interfaceC1035470cwY = ((InputPanelGroupChatView) aLambdaS166S0110000_24.l0).d;
        if (interfaceC1035470cwY != null) {
            interfaceC1035470cwY.onDelete();
        }
        ((InputPanelGroupChatView) aLambdaS166S0110000_24.l0).D1(aLambdaS166S0110000_24.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS166S0110000_24 aLambdaS166S0110000_24, Object obj, Object obj2) {
        int i;
        View adLayoutMask = (View) obj;
        MentionEditText editText = (MentionEditText) obj2;
        Intrinsics.checkNotNullParameter(adLayoutMask, "adLayoutMask");
        Intrinsics.checkNotNullParameter(editText, "editText");
        if (aLambdaS166S0110000_24.z1) {
            i = 0;
        } else {
            i = 8;
        }
        adLayoutMask.setVisibility(i);
        editText.setEnabled(!aLambdaS166S0110000_24.z1);
        editText.setFocusable(false);
        if (adLayoutMask.getVisibility() == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(adLayoutMask, new ACListenerS61S0100000_24((CommentInputFragment) aLambdaS166S0110000_24.l0, 58));
        }
        return Unit.INSTANCE;
    }
}
