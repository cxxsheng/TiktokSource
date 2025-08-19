package com.ss.android.ugc.aweme.sharefeed.dialog.sharepanelmodel;

import X.AbstractC1069060doj;
import X.C03H3;
import X.C1065070diI;
import X.C1069070dok;
import X.C1846690y2y;
import X.C1847680y4Z;
import X.InterfaceC1066490dka;
import X.InterfaceC1070230dqc;
import X.InterfaceC945000aad;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS37S0200000_24;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ScrollView;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMFakeWriteAwemeShareCountEvent;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public class SocialEditPanelPresenter extends QPresenter {
    public DuxButton a;
    public DuxButton b;
    public EditText c;
    public ScrollView d;
    public final InterfaceC1066490dka e = C1846690y2y.LIZIZ.LJIIL();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(610));

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        super.onUnBind();
        this.e.destroy();
    }

    public static Aweme V(SharePanelModel model) {
        String str;
        Intrinsics.checkNotNullParameter(model, "model");
        Object obj = model.LJIIJ().LJFF.getExtras().get("item_id_string");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Aweme awemeExtractAwemeFromSharePackage = ShareUtilImpl.LJJJLIIL().extractAwemeFromSharePackage(model.LJIIJ().LJFF);
        if (awemeExtractAwemeFromSharePackage == null) {
            return AwemeService.LJIJI().getAwemeById(str);
        }
        return awemeExtractAwemeFromSharePackage;
    }

    public final ActionsManager T(final SharePanelModel model) {
        Aweme aweme;
        HashMap<String, Object> map;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC945000aad interfaceC945000aad = new InterfaceC945000aad() { // from class: X.0dqf
            @Override // X.InterfaceC945000aad
            public final Context getContext() {
                return this.a.getQContext().context();
            }

            @Override // X.InterfaceC945000aad
            public final void dismiss(String str) {
                Dialog dialog = model.e;
                if (dialog != null) {
                    dialog.dismiss();
                }
            }
        };
        AbstractC1069060doj abstractC1069060doj = model.l;
        Object obj = null;
        if (abstractC1069060doj != null && (map = abstractC1069060doj.LJ) != null) {
            obj = map.get("aweme");
        }
        if (!(obj instanceof Aweme) || (aweme = (Aweme) obj) == null) {
            aweme = new Aweme();
        }
        String string = model.LJIIJ().LJFF.getExtras().getString(ExtraKey.enterFrom.getValue(), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = model.LJIIJ().LJFF.getExtras().getString("enter_method", "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        Context context = getQContext().context();
        String string3 = model.LJIIJ().LJFF.getExtras().getString(Scene.SCENE_SERVICE, "");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return new ActionsManager(interfaceC945000aad, aweme, string, "", string2, context, string3, "", "", null, null, null, 3584);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        DmtEditText dmtEditText;
        ViewGroup.LayoutParams layoutParams;
        AbstractC1069060doj abstractC1069060doj;
        DialogFragment dialogFragment;
        SocialIMViewModel socialIMViewModel;
        MutableLiveData<Boolean> mutableLiveData;
        DialogFragment dialogFragment2;
        MutableLiveData<List<IMContact>> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4;
        EditText editText;
        if (!(qModel instanceof SharePanelModel)) {
            return;
        }
        this.a = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.b5b);
        this.b = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.send);
        this.c = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.hek);
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService().LJJ(this.c, new ALambdaS855S0100000_24(this, 716));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        gradientDrawable.setSize((int) TypedValue.applyDimension(1, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), -1);
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(UGFileUtilsKt.getContext().getResources(), R.color.__res_0x7f060156));
        if (Build.VERSION.SDK_INT >= 29 && (editText = this.c) != null) {
            editText.setTextCursorDrawable(gradientDrawable);
        }
        this.d = (ScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.fn);
        InterfaceC1066490dka interfaceC1066490dka = this.e;
        EditText editText2 = this.c;
        if (editText2 instanceof DmtEditText) {
            dmtEditText = (DmtEditText) editText2;
        } else {
            dmtEditText = null;
        }
        interfaceC1066490dka.LIZIZ(dmtEditText);
        DuxButton duxButton = this.b;
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS37S0200000_24(qModel, this, 91));
        }
        DuxButton duxButton2 = this.a;
        if (duxButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS18S0200000_4(qModel, this, 321));
        }
        SharePanelModel sharePanelModel = (SharePanelModel) qModel;
        AbstractC1069060doj abstractC1069060doj2 = sharePanelModel.l;
        if (abstractC1069060doj2 != null && (dialogFragment2 = abstractC1069060doj2.LIZLLL) != null) {
            C1069070dok c1069070dok = (C1069070dok) qModel;
            SocialIMViewModel socialIMViewModel2 = (SocialIMViewModel) C1065070diI.LIZ(c1069070dok, SocialIMViewModel.class, null);
            if (socialIMViewModel2 != null && (mutableLiveData4 = socialIMViewModel2.a) != null) {
                mutableLiveData4.observe(dialogFragment2, new C03H3(new ALambdaS908S0100000_24(this, 641)));
            }
            SocialIMViewModel socialIMViewModel3 = (SocialIMViewModel) C1065070diI.LIZ(c1069070dok, SocialIMViewModel.class, null);
            if (socialIMViewModel3 != null && (mutableLiveData3 = socialIMViewModel3.n) != null) {
                mutableLiveData3.observe(dialogFragment2, new C03H3(new ALambdaS908S0100000_24(this, 642)));
            }
            SocialIMViewModel socialIMViewModel4 = (SocialIMViewModel) C1065070diI.LIZ(c1069070dok, SocialIMViewModel.class, null);
            if (socialIMViewModel4 != null && (mutableLiveData2 = socialIMViewModel4.e) != null) {
                mutableLiveData2.observe(dialogFragment2, new C03H3(new ALambdaS908S0100000_24(this, 643)));
            }
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.hfh);
        InterfaceC1070230dqc interfaceC1070230dqcLIZJ = C1846690y2y.LIZIZ.LIZJ("SocialPanelModel", viewGroup, sharePanelModel.LJIIJ().LJFF, Boolean.valueOf(sharePanelModel.c), Boolean.TRUE);
        if (interfaceC1070230dqcLIZJ != null && (abstractC1069060doj = sharePanelModel.l) != null && (dialogFragment = abstractC1069060doj.LIZLLL) != null && (socialIMViewModel = (SocialIMViewModel) C1065070diI.LIZ(sharePanelModel, SocialIMViewModel.class, null)) != null && (mutableLiveData = socialIMViewModel.a) != null) {
            mutableLiveData.observe(dialogFragment, new C03H3(new ALambdaS908S0100000_24(interfaceC1070230dqcLIZJ, 640)));
        }
        int i = sharePanelModel.p;
        if (i > 0 && (layoutParams = viewGroup.getLayoutParams()) != null) {
            layoutParams.height = i - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
    }

    public static void U(int i, SharePanelModel sharePanelModel) {
        Long lValueOf;
        AwemeStatistics statistics;
        if (sharePanelModel == null) {
            return;
        }
        Aweme awemeV = V(sharePanelModel);
        String aid = null;
        if (awemeV != null && (statistics = awemeV.getStatistics()) != null) {
            lValueOf = Long.valueOf(statistics.getShareCount());
        } else {
            lValueOf = null;
        }
        if (awemeV != null) {
            aid = awemeV.getAid();
        }
        EventBusWrapper.post(new IMFakeWriteAwemeShareCountEvent("feed_panel_share", aid, i, lValueOf));
    }

    public static void X(SharePackage sharePackage, String errorMsg, boolean z) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        C1847680y4Z.LIZIZ.LIZ(z, 1, sharePackage, errorMsg, null, null);
    }

    public static void W(SocialEditPanelPresenter socialEditPanelPresenter, SharePanelModel model, String shareButtonType) {
        int iIntValue;
        MutableLiveData<List<IMContact>> mutableLiveData;
        List<IMContact> value;
        Integer numValueOf;
        socialEditPanelPresenter.getClass();
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(shareButtonType, "shareButtonType");
        C1847680y4Z c1847680y4Z = C1847680y4Z.LIZIZ;
        String string = model.LJIIJ().LJFF.getExtras().getString("enter_from");
        if (string == null) {
            string = "";
        }
        SocialIMViewModel socialIMViewModel = (SocialIMViewModel) C1065070diI.LIZ(model, SocialIMViewModel.class, null);
        if (socialIMViewModel != null && (mutableLiveData = socialIMViewModel.e) != null && (value = mutableLiveData.getValue()) != null && (numValueOf = Integer.valueOf(value.size())) != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        c1847680y4Z.LIZLLL(1, string, shareButtonType, iIntValue, null);
    }
}
