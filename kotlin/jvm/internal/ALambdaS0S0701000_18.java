package kotlin.jvm.internal;

import X.AbstractC747590TEc;
import X.C0TEX;
import X.C0TEZ;
import X.C1065250dia;
import X.C2268221DjV;
import X.C746210T8u;
import X.C747570TEa;
import X.C747580TEb;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS19S0300000_18;
import Y.ACListenerS1S0400000_2;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.VideoSyncSettingItemV2;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS0S0701000_18 extends Lambda implements Function1 {
    public final int $t;
    public int i7;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0701000_18 aLambdaS0S0701000_18, Object obj) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        float fFloatValue;
        String string;
        C0TEX it = (C0TEX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BasePublishSwitchSettingItem basePublishSwitchSettingItem = (BasePublishSwitchSettingItem) aLambdaS0S0701000_18.l6;
        RemoteImageView remoteImageView = (RemoteImageView) aLambdaS0S0701000_18.l0;
        DuxTextView duxTextView = (DuxTextView) aLambdaS0S0701000_18.l5;
        RemoteImageView remoteImageView2 = (RemoteImageView) aLambdaS0S0701000_18.l2;
        View view = (View) aLambdaS0S0701000_18.l1;
        DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) aLambdaS0S0701000_18.l4;
        DisplayPosition displayPosition = (DisplayPosition) aLambdaS0S0701000_18.l3;
        int i = aLambdaS0S0701000_18.i7;
        basePublishSwitchSettingItem.LJJIJ(remoteImageView, it.LIZ);
        C0TEZ c0tez = it.LIZIZ;
        AbstractC747590TEc abstractC747590TEc = c0tez.LIZ;
        if (abstractC747590TEc instanceof C747570TEa) {
            duxTextView.setText(((C747570TEa) abstractC747590TEc).LIZ);
        } else if (abstractC747590TEc instanceof C747580TEb) {
            duxTextView.setText(((C747580TEb) abstractC747590TEc).LIZ);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        Integer num = c0tez.LIZIZ;
        if (num != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = num.intValue();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(basePublishSwitchSettingItem.LIZIZ.getActivity(), R.color.__res_0x7f0616ee);
        }
        duxTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        Float f = c0tez.LIZJ;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 15.0f;
        }
        duxTextView.setTextSize(fFloatValue);
        if (C746210T8u.LIZ() && it.LIZJ != null && it.LIZLLL != null && !C2268221DjV.LIZ().LJJLIIIJLJLI().isFontScaleMode()) {
            basePublishSwitchSettingItem.LJJIJ(remoteImageView2, it.LIZJ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView2, new ACListenerS19S0300000_18(it, basePublishSwitchSettingItem, remoteImageView2, 1));
            int iDp2px = UnitUtils.dp2px(50.0d);
            C1065250dia.LIZIZ(iDp2px, iDp2px, remoteImageView2);
        }
        AbstractC747590TEc abstractC747590TEc2 = it.LJFF;
        if (abstractC747590TEc2 instanceof C747570TEa) {
            string = basePublishSwitchSettingItem.LIZIZ.getActivity().getString(((C747570TEa) it.LJFF).LIZ);
        } else if (abstractC747590TEc2 instanceof C747580TEb) {
            string = ((C747580TEb) abstractC747590TEc2).LIZ;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        view.setContentDescription(string);
        dmtSettingSwitch.setChecked(it.LJ);
        dmtSettingSwitch.setEnableTouch(false);
        if (it.LJI) {
            view.setAlpha(1.0f);
            Intrinsics.checkNotNull(view);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS1S0400000_2(view, dmtSettingSwitch, basePublishSwitchSettingItem, displayPosition, i, 32));
        } else {
            view.setAlpha(0.5f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(basePublishSwitchSettingItem, displayPosition, (DisplayPosition) i, 1081));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS0S0701000_18 r25, java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 927
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S0701000_18.invoke$0(kotlin.jvm.internal.ALambdaS0S0701000_18, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S0701000_18(BasePublishSwitchSettingItem basePublishSwitchSettingItem, BasePublishSwitchSettingItem<API> basePublishSwitchSettingItem2, RemoteImageView remoteImageView, DuxTextView duxTextView, RemoteImageView remoteImageView2, View view, DmtSettingSwitch dmtSettingSwitch, DisplayPosition displayPosition, int i) {
        super(1);
        this.$t = i;
        this.l6 = basePublishSwitchSettingItem;
        this.l0 = basePublishSwitchSettingItem2;
        this.l5 = remoteImageView;
        this.l2 = duxTextView;
        this.l1 = remoteImageView2;
        this.l4 = view;
        this.l3 = dmtSettingSwitch;
        this.i7 = displayPosition;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0701000_18(VideoSyncSettingItemV2 videoSyncSettingItemV2, LifecycleOwner lifecycleOwner, DisplayPosition displayPosition, DuxImageView duxImageView, View view, DuxTextView duxTextView, RecyclerView recyclerView, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l6 = videoSyncSettingItemV2;
        this.l0 = lifecycleOwner;
        this.l3 = displayPosition;
        this.l1 = duxImageView;
        this.l2 = view;
        this.l5 = duxTextView;
        this.l4 = recyclerView;
        this.i7 = i;
    }
}
