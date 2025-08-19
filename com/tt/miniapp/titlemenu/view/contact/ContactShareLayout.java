package com.tt.miniapp.titlemenu.view.contact;

import X.C0XNL;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.graphics.Rect;
import android.text.InputFilter;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.business.appstatus.PageCustomModel;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.im.ImService;
import com.bytedance.bdp.appbase.service.protocol.share.ShareService;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.InputMethodUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.cpapi.apt.api.miniappBasic.builder.OnShareAppMessageApiInvokeParamBuilder;
import com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardObserver;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.keyboarddetect.KeyBoardHeightService;
import com.tt.miniapp.share.MiniAppShareContextService;
import com.tt.miniapp.titlemenu.BdpMenuDialogV2;
import com.tt.miniapp.titlemenu.MenuHelper;
import com.tt.miniapp.titlemenu.view.contact.ContactListAdapter;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class ContactShareLayout {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public TextView cancelButton;
    public final List<Object> contactDataList;
    public ContactListAdapter contactListAdapter;
    public RecyclerView contactRecyclerView;
    public AppCompatEditText editText;
    public int keyboardHeight;
    public View keyboardPlaceholder;
    public final BdpMenuDialogV2 menu;
    public LinearLayout rootLayout;
    public final Set<Integer> selectedContactIndexSet;
    public TextView sendButton;
    public LinearLayout shareEditContainer;

    public static final class Companion {
    }

    public final LinearLayout getRootLayout() {
        LinearLayout linearLayout = this.rootLayout;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootLayout");
        return null;
    }

    private final void initCancelButton() {
        TextView textView = this.cancelButton;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.view.contact.ContactShareLayout.initCancelButton.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_titlemenu_view_contact_ContactShareLayout$initCancelButton$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_titlemenu_view_contact_ContactShareLayout$initCancelButton$1__onClick$___twin___(View view) {
                ContactShareLayout.this.menu.switchFriendListShareStatus();
            }

            public static void com_tt_miniapp_titlemenu_view_contact_ContactShareLayout$initCancelButton$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_titlemenu_view_contact_ContactShareLayout$initCancelButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_tt_miniapp_titlemenu_view_contact_ContactShareLayout$initCancelButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_tt_miniapp_titlemenu_view_contact_ContactShareLayout$initCancelButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_tt_miniapp_titlemenu_view_contact_ContactShareLayout$initCancelButton$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.tit2.v.con21.ContactShareLayout$initCancelButton$1", "com_tt_miniapp_titlemenu_view_contact_ContactShareLayout$initCancelButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    private final void initSendButton() {
        TextView textView = this.sendButton;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendButton");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.view.contact.ContactShareLayout.initSendButton.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_titlemenu_view_contact_ContactShareLayout$initSendButton$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_titlemenu_view_contact_ContactShareLayout$initSendButton$1__onClick$___twin___(View view) {
                boolean z;
                BdpShareService bdpShareService = (BdpShareService) BdpManager.getInst().getService(BdpShareService.class);
                AppCompatEditText appCompatEditText = ContactShareLayout.this.editText;
                if (appCompatEditText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editText");
                    appCompatEditText = null;
                }
                String strValueOf = String.valueOf(appCompatEditText.getText());
                ContactShareLayout contactShareLayout = ContactShareLayout.this;
                Set<Integer> set = contactShareLayout.selectedContactIndexSet;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    arrayList.add(contactShareLayout.contactDataList.get(((Number) it.next()).intValue()));
                }
                bdpShareService.addShareInfo(TuplesKt.to(strValueOf, arrayList));
                ContactShareLayout.this.menu.dismissDirectly();
                ((ShareService) ContactShareLayout.this.appContext.getService(ShareService.class)).setSharePosition("friend_list");
                MiniAppStatusService miniAppStatusService = (MiniAppStatusService) ContactShareLayout.this.appContext.getService(MiniAppStatusService.class);
                String currentWebViewUrl = miniAppStatusService.getCurrentWebViewUrl();
                if (currentWebViewUrl == null) {
                    currentWebViewUrl = "";
                }
                PageCustomModel pageModal = miniAppStatusService.getPageModal(miniAppStatusService.getCurPage());
                InnerEventHelper.mpShareClickEvent(ContactShareLayout.this.appContext, "friend_list", "quick_share", currentWebViewUrl);
                MiniAppShareContextService miniAppShareContextService = (MiniAppShareContextService) ContactShareLayout.this.appContext.getService(MiniAppShareContextService.class);
                OnShareAppMessageApiInvokeParamBuilder onShareAppMessageApiInvokeParamBuilderCreate = OnShareAppMessageApiInvokeParamBuilder.create();
                onShareAppMessageApiInvokeParamBuilderCreate.from("quick_share");
                onShareAppMessageApiInvokeParamBuilderCreate.webViewUrl(currentWebViewUrl);
                if (pageModal != null) {
                    z = pageModal.LIZIZ;
                } else {
                    z = true;
                }
                onShareAppMessageApiInvokeParamBuilderCreate.LIZ.put("isDefaultShare", Boolean.valueOf(z));
                onShareAppMessageApiInvokeParamBuilderCreate.channel("friend_list");
                miniAppShareContextService.sendOnAppShareMessageEvent(onShareAppMessageApiInvokeParamBuilderCreate);
            }

            public static void com_tt_miniapp_titlemenu_view_contact_ContactShareLayout$initSendButton$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2437531 viewOnClickListenerC2437531, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_titlemenu_view_contact_ContactShareLayout$initSendButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2437531, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2437531.getClass().getName());
                    com_tt_miniapp_titlemenu_view_contact_ContactShareLayout$initSendButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2437531, view);
                }
            }

            public static void com_tt_miniapp_titlemenu_view_contact_ContactShareLayout$initSendButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2437531 viewOnClickListenerC2437531, View view) {
                String simpleName;
                viewOnClickListenerC2437531.com_tt_miniapp_titlemenu_view_contact_ContactShareLayout$initSendButton$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2437531.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.tit2.v.con21.ContactShareLayout$initSendButton$1", "com_tt_miniapp_titlemenu_view_contact_ContactShareLayout$initSendButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    private final void initView() {
        initContactList();
        initEditText();
        initCancelButton();
        initSendButton();
        updateData(((ImService) this.appContext.getService(ImService.class)).getRecentContactCache());
    }

    public final void showEdit() {
        LinearLayout linearLayout = this.shareEditContainer;
        View view = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareEditContainer");
            linearLayout = null;
        }
        linearLayout.setVisibility(0);
        View view2 = this.keyboardPlaceholder;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keyboardPlaceholder");
        } else {
            view = view2;
        }
        view.setVisibility(0);
    }

    private final void initEditText() {
        ((KeyBoardHeightService) this.appContext.getService(KeyBoardHeightService.class)).addObserver(new IKeyboardObserver() { // from class: com.tt.miniapp.titlemenu.view.contact.ContactShareLayout.initEditText.1
            @Override // com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardObserver
            public final void onKeyboardHeightChanged(int i, int i2) {
                boolean zIsKeyboardActive = UIUtils.isKeyboardActive(i);
                int iDip2Px = (int) UIUtils.dip2Px(ContactShareLayout.this.appContext.getApplicationContext(), 52.0f);
                int iDip2Px2 = (int) UIUtils.dip2Px(ContactShareLayout.this.appContext.getApplicationContext(), 154.0f);
                View view = null;
                if (zIsKeyboardActive) {
                    ContactShareLayout.this.keyboardHeight = i;
                    AnimatorSet animatorSet = new AnimatorSet();
                    ContactShareLayout contactShareLayout = ContactShareLayout.this;
                    Animator[] animatorArr = new Animator[2];
                    MenuHelper menuHelper = MenuHelper.INSTANCE;
                    AppCompatEditText appCompatEditText = contactShareLayout.editText;
                    if (appCompatEditText == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editText");
                        appCompatEditText = null;
                    }
                    animatorArr[0] = menuHelper.createChangeHeightAnimator(appCompatEditText, iDip2Px, 200L);
                    View view2 = contactShareLayout.keyboardPlaceholder;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("keyboardPlaceholder");
                    } else {
                        view = view2;
                    }
                    animatorArr[1] = menuHelper.createChangeHeightAnimator(view, contactShareLayout.keyboardHeight, 200L);
                    animatorSet.playTogether(animatorArr);
                    animatorSet.start();
                    return;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                ContactShareLayout contactShareLayout2 = ContactShareLayout.this;
                Animator[] animatorArr2 = new Animator[2];
                MenuHelper menuHelper2 = MenuHelper.INSTANCE;
                AppCompatEditText appCompatEditText2 = contactShareLayout2.editText;
                if (appCompatEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editText");
                    appCompatEditText2 = null;
                }
                animatorArr2[0] = menuHelper2.createChangeHeightAnimator(appCompatEditText2, iDip2Px2, 200L);
                View view3 = contactShareLayout2.keyboardPlaceholder;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keyboardPlaceholder");
                } else {
                    view = view3;
                }
                animatorArr2[1] = menuHelper2.createChangeHeightAnimator(view, 0, 200L);
                animatorSet2.playTogether(animatorArr2);
                animatorSet2.start();
            }
        });
        AppCompatEditText appCompatEditText = this.editText;
        if (appCompatEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            appCompatEditText = null;
        }
        appCompatEditText.setFilters(new C2437522[]{new InputFilter.LengthFilter() { // from class: com.tt.miniapp.titlemenu.view.contact.ContactShareLayout.initEditText.2
            {
                super(LivePhotoEditExperiments.DEFAULT);
            }

            @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
            public CharSequence filter(CharSequence source, int i, int i2, Spanned dest, int i3, int i4) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(dest, "dest");
                int max = getMax() - (dest.length() - (i4 - i3));
                if (max <= 0) {
                    ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showToast(ContactShareLayout.this.appContext.getApplicationContext(), ResUtils.getString(R.string.__res_0x7f115b66), null);
                    return "";
                }
                if (max >= i2 - i) {
                    return null;
                }
                int i5 = max + i;
                if (Character.isHighSurrogate(source.charAt(i5 - 1)) && i5 - 1 == i) {
                    ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showToast(ContactShareLayout.this.appContext.getApplicationContext(), ResUtils.getString(R.string.__res_0x7f115b66), null);
                    return "";
                }
                return source.subSequence(i, i5);
            }
        }});
        hideKeyboardAndEdit();
    }

    public final void hideKeyboardAndEdit() {
        LinearLayout linearLayout = this.shareEditContainer;
        AppCompatEditText appCompatEditText = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareEditContainer");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        View view = this.keyboardPlaceholder;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keyboardPlaceholder");
            view = null;
        }
        view.setVisibility(8);
        AppCompatEditText appCompatEditText2 = this.editText;
        if (appCompatEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
        } else {
            appCompatEditText = appCompatEditText2;
        }
        InputMethodUtil.hideSoftKeyboard(appCompatEditText, this.appContext.getApplicationContext());
    }

    public final void removeFromParent() {
        ViewParent parent = getRootLayout().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, getRootLayout());
        resetSelectedContact();
        RecyclerView recyclerView = this.contactRecyclerView;
        AppCompatEditText appCompatEditText = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactRecyclerView");
            recyclerView = null;
        }
        recyclerView.scrollToPosition(0);
        AppCompatEditText appCompatEditText2 = this.editText;
        if (appCompatEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
        } else {
            appCompatEditText = appCompatEditText2;
        }
        appCompatEditText.setText("");
        hideKeyboardAndEdit();
    }

    public final void resetSelectedContact() {
        Iterator<T> it = this.selectedContactIndexSet.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            RecyclerView recyclerView = this.contactRecyclerView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactRecyclerView");
                recyclerView = null;
            }
            ContactListAdapter.ContactViewHolder contactViewHolder = (ContactListAdapter.ContactViewHolder) recyclerView.findViewHolderForLayoutPosition(iIntValue);
            if (contactViewHolder != null) {
                contactViewHolder.getContactView().updateSelectedStatus(false);
            }
        }
        this.selectedContactIndexSet.clear();
    }

    private final void initContactList() {
        this.contactListAdapter = new ContactListAdapter(this.appContext, this.contactDataList, this.selectedContactIndexSet, new ALambdaS948S0100000_11(this, 620));
        RecyclerView recyclerView = this.contactRecyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactRecyclerView");
            recyclerView = null;
        }
        ContactListAdapter contactListAdapter = this.contactListAdapter;
        if (contactListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactListAdapter");
            contactListAdapter = null;
        }
        recyclerView.setAdapter(contactListAdapter);
        RecyclerView recyclerView3 = this.contactRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactRecyclerView");
            recyclerView3 = null;
        }
        RecyclerView recyclerView4 = this.contactRecyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactRecyclerView");
            recyclerView4 = null;
        }
        recyclerView3.setLayoutManager(new LinearLayoutManager(recyclerView4.getContext(), 0, false));
        RecyclerView recyclerView5 = this.contactRecyclerView;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactRecyclerView");
        } else {
            recyclerView2 = recyclerView5;
        }
        recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tt.miniapp.titlemenu.view.contact.ContactShareLayout.initContactList.2
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                float fDip2Px;
                float fDip2Px2;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition > 0) {
                    fDip2Px = UIUtils.dip2Px(ContactShareLayout.this.appContext.getApplicationContext(), 4.0f);
                } else {
                    fDip2Px = UIUtils.dip2Px(ContactShareLayout.this.appContext.getApplicationContext(), 8.0f);
                }
                outRect.left = (int) fDip2Px;
                ContactListAdapter contactListAdapter2 = ContactShareLayout.this.contactListAdapter;
                if (contactListAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contactListAdapter");
                    contactListAdapter2 = null;
                }
                if (childAdapterPosition < contactListAdapter2.getItemCount() - 1) {
                    fDip2Px2 = UIUtils.dip2Px(ContactShareLayout.this.appContext.getApplicationContext(), 4.0f);
                } else {
                    fDip2Px2 = UIUtils.dip2Px(ContactShareLayout.this.appContext.getApplicationContext(), 8.0f);
                }
                outRect.right = (int) fDip2Px2;
            }
        });
    }

    public final void setRootLayout(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.rootLayout = linearLayout;
    }

    public final void updateData(final List<? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.isEmpty()) {
            BdpLogger.i("ContactShareLayout", "updateData, new data size = 0");
            getRootLayout().setVisibility(8);
            return;
        }
        RecyclerView recyclerView = this.contactRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactRecyclerView");
            recyclerView = null;
        }
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: com.tt.miniapp.titlemenu.view.contact.ContactShareLayout.updateData.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<Object> list = data;
                List<Object> listSubList = list.subList(0, RangesKt___RangesKt.coerceAtMost(list.size(), 25));
                this.contactDataList.clear();
                this.contactDataList.addAll(listSubList);
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateData, new data size = ");
                sb.append(listSubList.size());
                sb.append(", old data size = ");
                ContactListAdapter contactListAdapter = this.contactListAdapter;
                ContactListAdapter contactListAdapter2 = null;
                if (contactListAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contactListAdapter");
                    contactListAdapter = null;
                }
                sb.append(contactListAdapter.getItemCount() - 1);
                objArr[0] = StringBuilderCache.release(sb);
                BdpLogger.i("ContactShareLayout", objArr);
                ContactListAdapter contactListAdapter3 = this.contactListAdapter;
                if (contactListAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contactListAdapter");
                } else {
                    contactListAdapter2 = contactListAdapter3;
                }
                contactListAdapter2.notifyDataSetChanged();
                this.getRootLayout().setVisibility(0);
            }
        });
    }

    public final View render(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        View viewInflate = layoutInflater.inflate(R.layout.__res_0x7f0d24f9, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qro);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById(R.id.menu_friend_share_root)");
        setRootLayout((LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qrg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "view.findViewById(R.id.menu_contact_share_list)");
        this.contactRecyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qrj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "view.findViewById(R.id.m…end_share_edit_container)");
        this.shareEditContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qrk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "view.findViewById(R.id.m…u_friend_share_edit_text)");
        this.editText = (AppCompatEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qri);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "view.findViewById(R.id.menu_friend_share_cancel)");
        this.cancelButton = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qrp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "view.findViewById(R.id.menu_friend_share_send)");
        this.sendButton = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nw4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "view.findViewById(R.id.keyboard_placeholder)");
        this.keyboardPlaceholder = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        initView();
        return getRootLayout();
    }

    public ContactShareLayout(BdpMenuDialogV2 menu, BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.menu = menu;
        this.appContext = appContext;
        this.selectedContactIndexSet = new LinkedHashSet();
        this.contactDataList = new ArrayList();
    }
}
