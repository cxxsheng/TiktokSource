package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base;

import X.AbstractC746970TBs;
import X.AbstractC747590TEc;
import X.C0TA2;
import X.C0TDI;
import X.C0TEY;
import X.C0TEZ;
import X.C1386500m4j;
import X.C746980TBt;
import X.C746990TBu;
import X.C747570TEa;
import X.C747580TEb;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS1S0301000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.NonNullMutableLiveData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishLayoutViewIds;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS163S0101000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class BasePublishButtonSettingItem<API extends C0TA2> extends BasePublishSettingItem<API> {
    public TextView LJIIJJI;
    public TextView LJIIL;
    public final NonNullMutableLiveData<C0TEY> LJIILIIL;

    public abstract C0TEY LJJIIJZLJL();

    public void LJJIIZ(DisplayPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
    }

    public abstract void LJJIIZI(DisplayPosition displayPosition, int i);

    public final void LJJIII(C0TEY style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.LJIILIIL.LIZJ(style);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePublishButtonSettingItem(C0TDI params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIILIIL = new NonNullMutableLiveData<>(new ALambdaS849S0100000_18(this, 283));
    }

    public final void LJJIJ(TextView textView, C0TEZ c0tez, int i) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        float fFloatValue;
        AbstractC747590TEc abstractC747590TEc = c0tez.LIZ;
        if (abstractC747590TEc instanceof C747570TEa) {
            textView.setText(((C747570TEa) abstractC747590TEc).LIZ);
        } else if (abstractC747590TEc instanceof C747580TEb) {
            textView.setText(((C747580TEb) abstractC747590TEc).LIZ);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        Integer num = c0tez.LIZIZ;
        if (num != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = num.intValue();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZIZ.getActivity(), i);
        }
        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        Float f = c0tez.LIZJ;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 15.0f;
        }
        textView.setTextSize(fFloatValue);
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public View LJJI(LifecycleOwner containerLifecycleOwner, final DisplayPosition position, final int i) throws Throwable {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(containerLifecycleOwner, "containerLifecycleOwner");
        Intrinsics.checkNotNullParameter(position, "position");
        int iLIZ = PublishLayoutViewIds.LIZ("publish_setting_base_button_setting");
        String simpleName = getClass().getSimpleName();
        if (C1386500m4j.LIZ(iLIZ, simpleName)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C1386500m4j.LIZIZ(iLIZ, this.LIZIZ.getActivity(), simpleName, new ALambdaS163S0101000_18(this, iLIZ, 6));
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZIZ.getActivity()), iLIZ, null, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wz4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        final RemoteImageView remoteImageView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        final TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_hint);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        final TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJIIJJI = textView;
        this.LJIIL = textView2;
        LJJIII(LJJIIJZLJL());
        this.LJIILIIL.LIZIZ(containerLifecycleOwner, new Function1<C0TEY, Unit>(this) { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem$onCreateView$1
            public final /* synthetic */ BasePublishButtonSettingItem<API> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C0TEY c0tey) {
                String string;
                C0TEY it = c0tey;
                Intrinsics.checkNotNullParameter(it, "it");
                BasePublishButtonSettingItem<API> basePublishButtonSettingItem = this.this$0;
                RemoteImageView remoteImageView2 = remoteImageView;
                TextView textView3 = textView;
                TextView textView4 = textView2;
                View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                DisplayPosition displayPosition = position;
                int i2 = i;
                AbstractC746970TBs abstractC746970TBs = it.LIZ;
                basePublishButtonSettingItem.getClass();
                if (abstractC746970TBs instanceof C746990TBu) {
                    remoteImageView2.setImageResource(((C746990TBu) abstractC746970TBs).LIZ);
                } else if (abstractC746970TBs instanceof C746980TBt) {
                    remoteImageView2.setImageURI(((C746980TBt) abstractC746970TBs).LIZ);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                basePublishButtonSettingItem.LJJIJ(textView3, it.LIZIZ, R.color.__res_0x7f0616ee);
                if (it.LIZJ != null) {
                    textView4.setVisibility(0);
                    basePublishButtonSettingItem.LJJIJ(textView4, it.LIZJ, R.color.__res_0x7f0616f2);
                } else {
                    textView4.setVisibility(8);
                }
                AbstractC747590TEc abstractC747590TEc = it.LIZLLL;
                if (abstractC747590TEc instanceof C747570TEa) {
                    string = basePublishButtonSettingItem.LIZIZ.getActivity().getString(((C747570TEa) it.LIZLLL).LIZ);
                } else if (abstractC747590TEc instanceof C747580TEb) {
                    string = ((C747580TEb) abstractC747590TEc).LIZ;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                view.setContentDescription(string);
                if (it.LJ) {
                    view.setAlpha(1.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS1S0301000_2(i2, basePublishButtonSettingItem, view, displayPosition, 13));
                } else {
                    view.setAlpha(0.5f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2((BasePublishButtonSettingItem) basePublishButtonSettingItem, displayPosition, (DisplayPosition) i2, 1080));
                }
                return Unit.INSTANCE;
            }
        });
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static void LJJIIJ(BasePublishButtonSettingItem basePublishButtonSettingItem, C0TEZ c0tez, C747580TEb c747580TEb, boolean z, int i) {
        AbstractC746970TBs icon;
        boolean z2 = z;
        AbstractC747590TEc contentDescription = c747580TEb;
        C0TEZ c0tez2 = c0tez;
        C0TEZ title = null;
        if ((i & 1) != 0) {
            icon = basePublishButtonSettingItem.LJIILIIL.LIZ().LIZ;
        } else {
            icon = null;
        }
        if ((i & 2) != 0) {
            title = basePublishButtonSettingItem.LJIILIIL.LIZ().LIZIZ;
        }
        if ((i & 4) != 0) {
            c0tez2 = basePublishButtonSettingItem.LJIILIIL.LIZ().LIZJ;
        }
        if ((i & 8) != 0) {
            contentDescription = basePublishButtonSettingItem.LJIILIIL.LIZ().LIZLLL;
        }
        if ((i & 16) != 0) {
            z2 = basePublishButtonSettingItem.LJIILIIL.LIZ().LJ;
        }
        basePublishButtonSettingItem.getClass();
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        basePublishButtonSettingItem.LJIILIIL.LIZJ(new C0TEY(icon, title, c0tez2, contentDescription, z2));
    }
}
