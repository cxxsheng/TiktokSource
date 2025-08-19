package kotlin.jvm.internal;

import X.AbstractC1825440xUh;
import Y.ACListenerS43S0100000_6;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes52.dex */
public class ALambdaS994S0100000_6 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS994S0100000_6(AbstractC1825440xUh abstractC1825440xUh, AbstractC1825440xUh<StickerAdapter<GenericEffectPanelModel>> abstractC1825440xUh2) {
        super(3);
        this.$t = abstractC1825440xUh2;
        this.l0 = abstractC1825440xUh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS994S0100000_6(AbstractStickerFragment abstractStickerFragment, AbstractStickerFragment<StickerAdapter<Effect>> abstractStickerFragment2) {
        super(3);
        this.$t = abstractStickerFragment2;
        this.l0 = abstractStickerFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS994S0100000_6 aLambdaS994S0100000_6, Object obj, Object obj2, Object obj3) {
        TextView title = (TextView) obj;
        TextView desc = (TextView) obj2;
        TextView button = (TextView) obj3;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(button, "button");
        title.setText(R.string.__res_0x7f11b48d);
        desc.setText(R.string.__res_0x7f11b489);
        button.setText(R.string.__res_0x7f11b495);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS43S0100000_6((AbstractC1825440xUh) aLambdaS994S0100000_6.l0, 587));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS994S0100000_6 aLambdaS994S0100000_6, Object obj, Object obj2, Object obj3) {
        TextView title = (TextView) obj;
        TextView desc = (TextView) obj2;
        TextView button = (TextView) obj3;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(button, "button");
        title.setText(R.string.__res_0x7f11b48d);
        desc.setText(R.string.__res_0x7f11b489);
        button.setText(R.string.__res_0x7f11b495);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS43S0100000_6((AbstractStickerFragment) aLambdaS994S0100000_6.l0, 589));
        return Unit.INSTANCE;
    }
}
