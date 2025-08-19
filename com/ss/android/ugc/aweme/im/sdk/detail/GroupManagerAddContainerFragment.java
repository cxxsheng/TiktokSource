package com.ss.android.ugc.aweme.im.sdk.detail;

import X.C397540FbZ;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.GroupManagerAddFragment;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupManagerAddContainerFragment extends DialogFragment implements SceneInterface {
    public static final C397540FbZ Companion = new Object() { // from class: X.0FbZ
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String mConversationId;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/detail/GroupManagerAddContainerFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "GroupManagerAddContainerFragment";
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final void addFragment() {
        FragmentTransaction fragmentTransactionBeginTransaction;
        GroupManagerAddFragment groupManagerAddFragment = new GroupManagerAddFragment();
        String str = null;
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(9, null);
        String str2 = this.mConversationId;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConversationId");
        } else {
            str = str2;
        }
        EnterRelationParams enterRelationParams = builderLIZ.LIZ;
        enterRelationParams.A = str;
        enterRelationParams.R = true;
        builderLIZ.LIZIZ("source_chat_room", "source");
        EnterRelationParams enterRelationParams2 = builderLIZ.LIZ;
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_enter_relation_select_params", enterRelationParams2);
        groupManagerAddFragment.setArguments(bundle);
        FragmentManager childFragmentManager = getChildFragmentManager();
        if (childFragmentManager != null && (fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.add(R.id.k9y, groupManagerAddFragment, "GroupManagerAddContainerFragment");
            fragmentTransactionBeginTransaction.addToBackStack("GroupManagerAddContainerFragment");
            fragmentTransactionBeginTransaction.commit();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
            attributes.flags = 67108864;
            attributes.gravity = 80;
            attributes.width = -1;
            attributes.height = (int) (UIUtils.getScreenHeight(window.getContext()) * 0.8d);
            window.setAttributes(attributes);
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
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("conversation_id");
            if (string == null) {
                string = "";
            }
            this.mConversationId = string;
        }
        addFragment();
        _$_findCachedViewById(R.id.k9y).setBackgroundResource(R.drawable.im_chat_room_add_manager_bg);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d18a2, viewGroup, false);
    }
}
