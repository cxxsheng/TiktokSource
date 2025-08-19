package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble;

import X.C2247681CrT;
import X.C2247691CrU;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class IMRecommendAiDoubleListDialog extends BaseBottomDialogFragment {
    public static final C2247691CrU Companion = new C2247691CrU();
    public final boolean canSetHeight = true;
    public View closeIv;
    public Conversation conversation;
    public String conversationId;
    public HashMap<String, String> extraExt;
    public final Integer fragmentHeight;
    public ImageView mangoColorBG;
    public View rootView;
    public String source;
    public DuxTextView titleTv;

    @JvmStatic
    public static final IMRecommendAiDoubleListDialog newInstance(String str, String str2, HashMap<String, String> map) {
        Companion.getClass();
        return C2247691CrU.LIZ(str, str2, map);
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public int layoutResource() {
        return R.layout.__res_0x7f0d1883;
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public boolean getCanSetHeight() {
        return this.canSetHeight;
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public Integer getFragmentHeight() {
        return this.fragmentHeight;
    }

    private final void setClickListener() {
        View view = this.closeIv;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2622));
        }
    }

    private final void showNormalView() {
        DuxTextView duxTextView = this.titleTv;
        if (duxTextView != null) {
            duxTextView.setText("添加 AI 分身");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        IMLog2.LJIIJ(IMModuleTag.MANGO_AI, "IMRecommendAiDoubleListDialog onDestroy", null);
        EventBus.getDefault().unregister(this);
    }

    public IMRecommendAiDoubleListDialog() {
        DuxWindowAdaptManager.INSTANCE.getClass();
        this.fragmentHeight = Integer.valueOf((int) (DuxWindowAdaptManager.LJI(null).LIZLLL * 0.825f));
        this.source = "";
    }

    private final void addAidoubleListFragment() {
        String str;
        String str2;
        IMAidoubleRecommendListFragment iMAidoubleRecommendListFragment = new IMAidoubleRecommendListFragment();
        Bundle bundle = new Bundle();
        bundle.putString("conversation_id", this.conversationId);
        HashMap<String, String> map = this.extraExt;
        String str3 = null;
        if (map != null) {
            str = map.get("enter_from");
        } else {
            str = null;
        }
        bundle.putString("enter_from", str);
        HashMap<String, String> map2 = this.extraExt;
        if (map2 != null) {
            str2 = map2.get("enter_method");
        } else {
            str2 = null;
        }
        bundle.putString("enter_method", str2);
        HashMap<String, String> map3 = this.extraExt;
        if (map3 != null) {
            str3 = map3.get("source");
        }
        bundle.putString("source", str3);
        HashMap<String, String> map4 = this.extraExt;
        if (map4 != null && map4.get(MiPushMessage.KEY_CONTENT) != null) {
            HashMap<String, String> map5 = this.extraExt;
            Intrinsics.checkNotNull(map5);
            bundle.putString(MiPushMessage.KEY_CONTENT, map5.get(MiPushMessage.KEY_CONTENT));
        }
        HashMap<String, String> map6 = this.extraExt;
        if (map6 != null && map6.get("task_id") != null) {
            HashMap<String, String> map7 = this.extraExt;
            Intrinsics.checkNotNull(map7);
            bundle.putString("task_id", map7.get("task_id"));
        }
        HashMap<String, String> map8 = this.extraExt;
        if (map8 != null && map8.get("task_token") != null) {
            HashMap<String, String> map9 = this.extraExt;
            Intrinsics.checkNotNull(map9);
            bundle.putString("task_token", map9.get("task_token"));
        }
        HashMap<String, String> map10 = this.extraExt;
        if (map10 != null && map10.get("task_group") != null) {
            HashMap<String, String> map11 = this.extraExt;
            Intrinsics.checkNotNull(map11);
            bundle.putString("task_group", map11.get("task_group"));
        }
        iMAidoubleRecommendListFragment.setArguments(bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.hkp, iMAidoubleRecommendListFragment, "IMAcbRecommendAiDoubleListDialog");
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        IMLog2.LJIIJ(IMModuleTag.MANGO_AI, "IMRecommendAiDoubleListDialog onCreate", null);
        EventBus.getDefault().register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C2247681CrT c2247681CrT) {
        String str;
        View view;
        IMModuleTag iMModuleTag = IMModuleTag.MANGO_AI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postAirecommendListDismissEvent, event?.source=");
        if (c2247681CrT != null) {
            str = c2247681CrT.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (c2247681CrT != null && c2247681CrT.LIZ != null && (view = this.closeIv) != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.1CrV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.dismissAllowingStateLoss();
                }
            }, 100L);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initView(View rootView) {
        ViewGroup.LayoutParams layoutParams;
        int iIntValue;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.rootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.k4l);
        this.closeIv = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.cjk);
        this.titleTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.vz6);
        this.mangoColorBG = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.bxz);
        View view = this.rootView;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            Integer fragmentHeight = getFragmentHeight();
            if (fragmentHeight != null) {
                iIntValue = fragmentHeight.intValue();
            } else {
                iIntValue = 0;
            }
            layoutParams.height = iIntValue;
        }
        showNormalView();
        addAidoubleListFragment();
        setClickListener();
    }
}
