package com.ss.android.ugc.aweme.chsi_auth;

import X.AnonymousClass0529;
import X.C01PN;
import X.C1007820cDx;
import X.C1007840cDz;
import X.C1878450ysC;
import X.C366201Np;
import X.C522001tv;
import X.C522101tw;
import Y.ACListenerS16S0200000_2;
import Y.AConsumerS110S0100000_23;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ChsiInfoCheckDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1007820cDx Companion = new Object() { // from class: X.0cDx
    };
    public TextView chsiConfirmText;
    public AnonymousClass0529 chsiInfoCheckCallback;
    public LinearLayout chsiInfoContainer;
    public TextView chsiInfoTitle;
    public TextView chsiInfoTryAgain;
    public AppCompatImageView closeBtn;
    public JsbInputParam jsbInputParam;
    public C522101tw ocrData;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/chsi_auth/ChsiInfoCheckDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ChsiInfoCheckDialogFragment";
    }

    private final void setChsiInfo() {
        C522101tw c522101tw;
        C522001tv c522001tvLIZ;
        String strLIZ;
        C01PN c01pn;
        TextView textView;
        Context context = getContext();
        if (context != null && (c522101tw = this.ocrData) != null && (c522001tvLIZ = c522101tw.LIZ()) != null) {
            String strLIZIZ = c522001tvLIZ.LIZIZ();
            if (strLIZIZ != null && (textView = this.chsiInfoTitle) != null) {
                textView.setText(strLIZIZ);
            }
            List<C366201Np> listLIZ = c522001tvLIZ.LIZ();
            if (listLIZ != null) {
                for (C366201Np c366201Np : listLIZ) {
                    FrameLayout frameLayout = new FrameLayout(context);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.topMargin = (int) C1878450ysC.LIZ(context, 16.0f);
                    layoutParams.setMarginStart((int) C1878450ysC.LIZ(context, 16.0f));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(14.0f);
                    textView2.setText(c366201Np.LIZIZ());
                    textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#C0161823"));
                    frameLayout.addView(textView2);
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(14.0f);
                    List<C01PN> listLIZJ = c366201Np.LIZJ();
                    if (listLIZJ == null || (c01pn = listLIZJ.get(0)) == null || (strLIZ = c01pn.LIZ()) == null) {
                        strLIZ = "";
                    }
                    textView3.setText(strLIZ);
                    textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#DA161823"));
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams2.setMarginStart((int) C1878450ysC.LIZ(context, 84.0f));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, layoutParams2);
                    frameLayout.addView(textView3);
                    LinearLayout linearLayout = this.chsiInfoContainer;
                    if (linearLayout != null) {
                        linearLayout.addView(frameLayout);
                    }
                }
            }
        }
    }

    public final void startInfoCheckRequest() {
        RequestInfo requestInfo;
        String productId;
        String requestAdditionalParams;
        boolean zBooleanValue;
        List<UserInfo> listEmptyList;
        RequestInfo requestInfo2;
        RequestInfo requestInfo3;
        Boolean boolIsBuyerUser;
        RequestInfo requestInfo4;
        JsbInputParam jsbInputParam = this.jsbInputParam;
        if (jsbInputParam != null && (requestInfo = jsbInputParam.getRequestInfo()) != null && (productId = requestInfo.getProductId()) != null) {
            JsbInputParam jsbInputParam2 = this.jsbInputParam;
            if (jsbInputParam2 == null || (requestInfo4 = jsbInputParam2.getRequestInfo()) == null || (requestAdditionalParams = requestInfo4.getRequestAdditionalParams()) == null) {
                requestAdditionalParams = "{}";
            }
            JsbInputParam jsbInputParam3 = this.jsbInputParam;
            if (jsbInputParam3 != null && (requestInfo3 = jsbInputParam3.getRequestInfo()) != null && (boolIsBuyerUser = requestInfo3.isBuyerUser()) != null) {
                zBooleanValue = boolIsBuyerUser.booleanValue();
            } else {
                zBooleanValue = false;
            }
            JsbInputParam jsbInputParam4 = this.jsbInputParam;
            if (jsbInputParam4 == null || (requestInfo2 = jsbInputParam4.getRequestInfo()) == null || (listEmptyList = requestInfo2.getUsers()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            RequestBody requestBody = new RequestBody(productId, requestAdditionalParams, Boolean.valueOf(zBooleanValue), listEmptyList, new EducationalBackgroundStruct(findValueByKey("name"), findValueByKey("id_card_no"), findValueByKey("school_name"), findValueByKey("leave_school_time"), findValueByKey("educational_level"), findValueByKey("learning_style")));
            ChsiInfoCheckApi.LIZ.getClass();
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addConverterFactory(GsonConverterFactory.create(C1007840cDz.LIZIZ())).build().create(ChsiInfoCheckApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            ((ChsiInfoCheckApi) objCreate).fetchChsiInfoCheckResult(requestBody).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS886S0100000_2(this, 180), 42), new AConsumerS110S0100000_23((Function1) new ALambdaS886S0100000_2(this, 181), 42));
        }
    }

    public final void setCurOcrData(C522101tw c522101tw) {
        this.ocrData = c522101tw;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCancelable(false);
    }

    private final String findValueByKey(String str) {
        C522001tv c522001tvLIZ;
        List<C366201Np> listLIZ;
        C01PN c01pn;
        String strLIZ;
        C522101tw c522101tw = this.ocrData;
        if (c522101tw != null && (c522001tvLIZ = c522101tw.LIZ()) != null && (listLIZ = c522001tvLIZ.LIZ()) != null) {
            int size = listLIZ.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if (TextUtils.equals(listLIZ.get(i).LIZ(), str)) {
                    List<C01PN> listLIZJ = listLIZ.get(i).LIZJ();
                    if (listLIZJ == null || (c01pn = listLIZJ.get(0)) == null || (strLIZ = c01pn.LIZ()) == null) {
                        break;
                    }
                    return strLIZ;
                }
                i++;
            }
        }
        return "";
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Object parent = view.getParent();
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            view2.setBackground(null);
            BottomSheetBehavior.from(view2).setState(3);
        }
        setChsiInfo();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1f11, viewGroup, false);
        this.chsiInfoTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dlz);
        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dlw);
        this.closeBtn = appCompatImageView;
        if (appCompatImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS16S0200000_2(appCompatImageView, this, 350));
        }
        this.chsiInfoContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dly);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dlx);
        this.chsiConfirmText = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(textView, this, 351));
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dl0);
        this.chsiInfoTryAgain = textView2;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS16S0200000_2(textView2, this, 352));
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
