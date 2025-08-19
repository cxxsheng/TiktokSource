package com.ss.android.ugc.aweme.teen.notice.message;

import X.C1471605ih;
import X.C205137158q;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.SafeBottomDialogFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TeenNoticeMoreFragment extends SafeBottomDialogFragment {
    public static final C1471605ih Companion = new Object() { // from class: X.05ih
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public BaseNotice baseNoticeItem;
    public Function0<Unit> confirmBlock;

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.SafeBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/notice/message/TeenNoticeMoreFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.SafeBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TeenNoticeMoreFragment";
    }

    public final BaseNotice getBaseNoticeItem() {
        return this.baseNoticeItem;
    }

    public final Function0<Unit> getConfirmBlock() {
        return this.confirmBlock;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final void initView() {
        C205137158q generalNoticeStruct;
        String strLJIILLIIL;
        BaseNotice baseNotice = this.baseNoticeItem;
        boolean z = false;
        if (baseNotice != null && baseNotice.getType() == 468) {
            z = true;
        }
        if (z) {
            ((TextView) _$_findCachedViewById(R.id.z83)).setText(getString(R.string.__res_0x7f11893c));
            _$_findCachedViewById(R.id.fu6).setVisibility(8);
            _$_findCachedViewById(R.id.rjq).setVisibility(8);
        } else {
            TextView textView = (TextView) _$_findCachedViewById(R.id.z83);
            BaseNotice baseNotice2 = this.baseNoticeItem;
            if (baseNotice2 == null || (generalNoticeStruct = baseNotice2.getGeneralNoticeStruct()) == null || (strLJIILLIIL = generalNoticeStruct.LJIILLIIL()) == null) {
                return;
            }
            textView.setText(strLJIILLIIL);
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.rjq);
            if (view_$_findCachedViewById != null) {
                UiExtKt.LJIL(view_$_findCachedViewById, new ALambdaS886S0100000_2(this, 386));
            }
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.b5b);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS40S0100000_2(this, 4160));
        }
    }

    public final void setBaseNoticeItem(BaseNotice baseNotice) {
        this.baseNoticeItem = baseNotice;
    }

    public final void setConfirmBlock(Function0<Unit> function0) {
        this.confirmBlock = function0;
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.SafeBottomDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View view;
        super.onActivityCreated(bundle);
        View view2 = getView();
        Object parent = null;
        if (view2 != null) {
            parent = view2.getParent();
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            view.setBackgroundColor(0);
        }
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

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d369a, viewGroup, false);
    }
}
