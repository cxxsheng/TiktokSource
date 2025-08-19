package com.ss.android.ugc.aweme.im.group.impl.common.ui.dialog.permission;

import X.AbstractC399120Fe7;
import X.C08QH;
import X.C08QI;
import X.C08QJ;
import X.C1754620veT;
import X.C23565095c;
import X.C23566095d;
import X.C556850Llw;
import X.InterfaceC1710110uUg;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes54.dex */
public final class GroupPermissionBottomSheetDialog extends BottomSheetDialogFragment implements C08QH {
    public static final C23565095c Companion = new C23565095c();
    public ViewGroup container;
    public AbstractC399120Fe7 controller;
    public DuxTextView title;
    public String uuid;
    public C23566095d viewModel;
    public final List<C08QI> itemHolderList = new ArrayList();
    public boolean clickEnable = true;

    @Override // X.C08QH
    public boolean isClickEnable() {
        return this.clickEnable;
    }

    private final void clearAllChecked() {
        Iterator<T> it = this.itemHolderList.iterator();
        while (it.hasNext()) {
            ViewExtentionKt.LIZIZ(((C08QI) it.next()).LIZIZ, false);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundColor(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        ConversationModelImpl conversationModelImpl;
        super.onDestroy();
        if (isRemoving()) {
            C23566095d c23566095d = this.viewModel;
            if (c23566095d != null) {
                TypeIntrinsics.asMutableMap(c23566095d.a).remove(this.uuid);
            }
            AbstractC399120Fe7 abstractC399120Fe7 = this.controller;
            if (abstractC399120Fe7 != null && (conversationModelImpl = abstractC399120Fe7.LIZJ) != null) {
                conversationModelImpl.LJIIL();
            }
        }
        this.controller = null;
    }

    @Override // X.C08QH
    public void enableClick(boolean z) {
        this.clickEnable = z;
    }

    @Override // X.C08QH
    public void setChecked(int i) {
        clearAllChecked();
        C08QI c08qi = (C08QI) CollectionsKt___CollectionsKt.getOrNull(this.itemHolderList, i);
        if (c08qi != null) {
            ViewExtentionKt.LIZIZ(c08qi.LIZIZ, true);
        }
    }

    private final View createDividerView(Context context) throws Resources.NotFoundException {
        int iDip2Px = (int) UIUtils.dip2Px(context, 0.5f);
        int iDip2Px2 = (int) UIUtils.dip2Px(context, 16.0f);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0600f2);
        View view = new View(context);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, iDip2Px);
        marginLayoutParams.setMarginStart(iDip2Px2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        view.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        final AbstractC399120Fe7 abstractC399120Fe7;
        super.onCreate(bundle);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.viewModel = (C23566095d) ViewModelProviders.of(fragmentActivityRequireActivity).get(C23566095d.class);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("key_params")) == null) {
            string = "";
        }
        this.uuid = string;
        C23566095d c23566095d = this.viewModel;
        if (c23566095d != null && (abstractC399120Fe7 = (AbstractC399120Fe7) ((LinkedHashMap) c23566095d.a).get(string)) != null) {
            abstractC399120Fe7.LIZIZ = this;
            String str = abstractC399120Fe7.LIZ;
            if (str != null && str.length() != 0 && str != null) {
                ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(str);
                abstractC399120Fe7.LIZJ = conversationModelImplLIZ;
                conversationModelImplLIZ.LJFF(new InterfaceC1710110uUg() { // from class: X.0uUe
                    @Override // com.bytedance.im.core.model.IConversationObserver
                    public final /* synthetic */ int getSortSeq() {
                        return 0;
                    }

                    @Override // com.bytedance.im.core.model.IConversationObserver
                    public final /* synthetic */ void onAddMembers(List list) {
                    }

                    @Override // com.bytedance.im.core.model.IConversationObserver
                    public final /* synthetic */ void onCreateConversation(Conversation conversation) {
                    }

                    @Override // com.bytedance.im.core.model.IConversationObserver
                    public final /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
                    }

                    @Override // com.bytedance.im.core.model.IConversationObserver
                    public final /* synthetic */ void onDissolveConversation(Conversation conversation) {
                    }

                    @Override // com.bytedance.im.core.model.IConversationObserver
                    public final /* synthetic */ void onLeaveConversation(Conversation conversation) {
                    }

                    @Override // com.bytedance.im.core.model.IConversationObserver
                    public final /* synthetic */ void onLoadMember2(String str2, List list) {
                    }

                    @Override // com.bytedance.im.core.model.IConversationObserver
                    public final /* synthetic */ void onPreloadMember(Map map) {
                        IConversationObserver.CC.$default$onPreloadMember(this, map);
                    }

                    @Override // com.bytedance.im.core.model.IConversationObserver
                    public final /* synthetic */ void onRemoveMembers(List list) {
                    }

                    @Override // com.bytedance.im.core.model.IConversationObserver
                    public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
                        IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
                    }

                    @Override // com.bytedance.im.core.model.IConversationObserver
                    public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                        return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
                    }

                    @Override // com.bytedance.im.core.model.IConversationObserver
                    public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
                        IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
                    }

                    @Override // com.bytedance.im.core.model.IConversationObserver
                    public final /* synthetic */ void onUpdateMembers(List list) {
                    }

                    @Override // com.bytedance.im.core.model.IConversationObserver
                    public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                        IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
                    }

                    @Override // com.bytedance.im.core.model.IConversationObserver
                    public final void onUpdateConversation(Conversation conversation, int i) {
                        if (conversation != null) {
                            abstractC399120Fe7.getClass();
                        }
                    }
                });
            }
            this.controller = abstractC399120Fe7;
            return;
        }
        dismissAllowingStateLoss();
        C556850Llw.LIZ("GroupSelectBottomSheetDialog controller is null", null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String strLIZLLL;
        List<C08QJ> listLIZIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.title = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jqf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.container = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        DuxTextView duxTextView = this.title;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
            duxTextView = null;
        }
        AbstractC399120Fe7 abstractC399120Fe7 = this.controller;
        if (abstractC399120Fe7 != null) {
            strLIZLLL = abstractC399120Fe7.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        duxTextView.setText(strLIZLLL);
        AbstractC399120Fe7 abstractC399120Fe72 = this.controller;
        if (abstractC399120Fe72 != null) {
            listLIZIZ = abstractC399120Fe72.LIZIZ();
        } else {
            listLIZIZ = null;
        }
        int iLIZ = 0;
        if (listLIZIZ != null) {
            Iterator<T> it = listLIZIZ.iterator();
            int i = 0;
            while (it.hasNext()) {
                it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ViewGroup viewGroup = this.container;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("container");
                    viewGroup = null;
                }
                C08QI c08qi = new C08QI(viewGroup, i, this.controller, this);
                this.itemHolderList.add(c08qi);
                ViewGroup viewGroup2 = this.container;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("container");
                    viewGroup2 = null;
                }
                viewGroup2.addView(c08qi.LIZ);
                if (i != CollectionsKt__CollectionsKt.getLastIndex(listLIZIZ)) {
                    ViewGroup viewGroup3 = this.container;
                    if (viewGroup3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("container");
                        viewGroup3 = null;
                    }
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    viewGroup3.addView(createDividerView(contextRequireContext));
                }
                i = i2;
            }
        }
        AbstractC399120Fe7 abstractC399120Fe73 = this.controller;
        if (abstractC399120Fe73 != null) {
            iLIZ = abstractC399120Fe73.LIZ();
        }
        setChecked(iLIZ);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d178c, viewGroup, true);
    }
}
