package com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch;

import X.C1102804Cx;
import X.C1435805cv;
import X.C1754050vdY;
import X.C1848170y5M;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C1DEC;
import X.C1DED;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.model.pad.IMPadComponent;
import com.bytedance.common.utility.UIUtils;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GifSearchHintDialogFragment extends ImHintDialogFragment implements IMPadComponent {
    public static final C1848170y5M Companion = new C1848170y5M();
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public Object handle;

    @JvmStatic
    public static final boolean shouldShow() {
        Companion.getClass();
        return C1848170y5M.LIZ();
    }

    @JvmStatic
    public static final boolean shouldShowV2() {
        Companion.getClass();
        return C1848170y5M.LIZIZ();
    }

    @JvmStatic
    public static final DialogFragment show(FragmentManager fragmentManager) {
        Companion.getClass();
        return C1848170y5M.LIZJ(fragmentManager);
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public void executePadAdaptOperation() {
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public float getPadAdaptContentPaddingTop() {
        return 6.0f;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public int getPadAdaptMaxHeight(float f, float f2) {
        return -1;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public PadBubbleDialogAnchorConfig getPadBubbleAnchorConfig() {
        return null;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public GifSearchHintDialogFragment getPointer() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/chat/input/gifsearch/GifSearchHintDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "GifSearchHintDialogFragment";
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public boolean isNeedTopBar() {
        return true;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public Object getHandle() {
        return this.handle;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public IMPadComponent.Type type() {
        return IMPadComponent.Type.IPadDialogAdapter;
    }

    private final void mobImpression() {
        C1866710yZG.onEventV3("emoji_recommend_popup_show");
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public /* bridge */ /* synthetic */ Object getPointer() {
        getPointer();
        return this;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @JvmStatic
    public static final GifSearchHintDialogFragment newInstance() {
        Companion.getClass();
        return new GifSearchHintDialogFragment();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        PlatformAbility.LIZIZ.getPad().LJIILL(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment
    public void onDialogShow() {
        if (!PlatformAbility.LIZIZ.getPad().LJI()) {
            super.onDialogShow();
        }
    }

    private final void mobDisplaySetting() {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_method", "click_popup");
        c1849320y7D.LJJIFFI("previous_page", "message");
        C1866710yZG.LJFF("display_settings", c1849320y7D.builder());
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public C1DEC getPadAdaptDialogConfig() {
        return new C1DEC(0, new C1DED(0.0f, 0.0f, 0.0f, 14.0f), false, 1019);
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public void setHandle(Object obj) {
        this.handle = obj;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PlatformAbility.LIZIZ.getPad().LJIIL(this);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    private final void initView(View view) throws Resources.NotFoundException {
        String string;
        String string2;
        int i;
        String string3;
        Resources resources;
        int i2;
        String string4;
        int i3;
        int i4;
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setSkipCollapsed(true);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.title);
        Context context = getContext();
        String string5 = null;
        if (context != null) {
            if (GifRecommendNameSetting.LIZ()) {
                i4 = R.string.__res_0x7f114043;
            } else {
                i4 = R.string.__res_0x7f114048;
            }
            string = context.getString(i4);
        } else {
            string = null;
        }
        textView.setText(string);
        if (UIUtils.getScreenHeight(getContext()) <= C1102804Cx.LIZ(getContext(), 640.0f)) {
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.content);
            Context context2 = getContext();
            if (context2 != null) {
                if (GifRecommendNameSetting.LIZ()) {
                    i3 = R.string.__res_0x7f114042;
                } else {
                    i3 = R.string.__res_0x7f114047;
                }
                string4 = context2.getString(i3);
            } else {
                string4 = null;
            }
            textView2.setText(string4);
        } else {
            TextView textView3 = (TextView) _$_findCachedViewById(R.id.content);
            Context context3 = getContext();
            if (context3 != null) {
                if (GifRecommendNameSetting.LIZ()) {
                    i = R.string.__res_0x7f114041;
                } else {
                    i = R.string.__res_0x7f114046;
                }
                string2 = context3.getString(i);
            } else {
                string2 = null;
            }
            textView3.setText(string2);
        }
        _$_findCachedViewById(R.id.action).setVisibility(8);
        TextView textView4 = (TextView) _$_findCachedViewById(R.id.nxv);
        Context context4 = getContext();
        if (context4 != null) {
            if (GifRecommendNameSetting.LIZ()) {
                i2 = R.string.__res_0x7f114044;
            } else {
                i2 = R.string.__res_0x7f114049;
            }
            string3 = context4.getString(i2);
        } else {
            string3 = null;
        }
        textView4.setText(string3);
        _$_findCachedViewById(R.id.nxv).setVisibility(0);
        ((AppCompatImageView) _$_findCachedViewById(R.id.close)).setBackgroundResource(R.drawable.im_ic_close_dialog_fragment_new);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.close), new ACListenerS40S0100000_2(this, 2654));
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.close);
        Context context5 = getContext();
        if (context5 != null && (resources = context5.getResources()) != null) {
            string5 = resources.getString(R.string.__res_0x7f113d12);
        }
        C1435805cv.LIZJ(view_$_findCachedViewById, string5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.nxv), new ACListenerS40S0100000_2(this, 2655));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        setMIsViewValid(true);
        C1754050vdY.LJ().LIZIZ.storeBoolean("HAS_GIF_SEARCH_HINT_SHOWN", true);
        initView(view);
        mobImpression();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1788, viewGroup, false);
    }
}
