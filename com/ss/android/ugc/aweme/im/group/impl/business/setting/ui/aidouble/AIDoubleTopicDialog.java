package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble;

import X.C0FXC;
import X.C1357505Cw;
import X.C1740710vI2;
import X.C1848800y6N;
import X.C1866710yZG;
import X.C20852316c2;
import X.C20852516c4;
import X.C20853116cA;
import X.C562980Lvp;
import X.C847820X7p;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import Y.AConsumerS129S0100000_42;
import Y.AObjectS461S0200000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ImGroupSettingApi;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleTopicDialog;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.model.AIDoubleTopic;
import com.ss.android.ugc.aweme.im.sdk.model.AIDoubleTopicResponse;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS40S0500000_42;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AIDoubleTopicDialog extends BottomSheetDialogFragment {
    public static final C20852516c4 Companion = new C20852516c4();
    public TextView actionBtn;
    public RemoteImageView avatarTag;
    public AvatarImageView avatarView;
    public ViewGroup bottomSheetContentView;
    public List<AIDoubleTopic> inputTopics;
    public ImageView ivBack;
    public IMUser mBotUser;
    public Conversation mConversation;
    public int mode;
    public RecyclerView recyclerView;
    public ViewTreeObserver.OnGlobalLayoutListener rvHeightObserver;
    public TextView tvDesc;
    public TextView tvTitle;
    public final CompositeDisposable disposables = new CompositeDisposable();
    public final int rv = UExKt.LIZIZ(CameraPositionSearchWaitTime.DEFAULT);

    public final IMUser getMBotUser() {
        return this.mBotUser;
    }

    public final Conversation getMConversation() {
        return this.mConversation;
    }

    public final int getMode() {
        return this.mode;
    }

    private final ViewTreeObserver.OnGlobalLayoutListener getHeightObserver() {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.rvHeightObserver;
        if (onGlobalLayoutListener != null) {
            return onGlobalLayoutListener;
        }
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener2 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.16c8
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int height;
                ViewGroup.LayoutParams layoutParams;
                RecyclerView recyclerView = this.a.recyclerView;
                if (recyclerView != null) {
                    height = recyclerView.getHeight();
                } else {
                    height = 0;
                }
                AIDoubleTopicDialog aIDoubleTopicDialog = this.a;
                if (height > aIDoubleTopicDialog.rv) {
                    RecyclerView recyclerView2 = aIDoubleTopicDialog.recyclerView;
                    if (recyclerView2 != null && (layoutParams = recyclerView2.getLayoutParams()) != null) {
                        layoutParams.height = this.a.rv;
                    }
                    RecyclerView recyclerView3 = this.a.recyclerView;
                    if (recyclerView3 != null) {
                        recyclerView3.requestLayout();
                    }
                }
            }
        };
        this.rvHeightObserver = onGlobalLayoutListener2;
        return onGlobalLayoutListener2;
    }

    public final Activity findActivity() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            Activity topActivity = ActivityStack.getTopActivity();
            Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
            return topActivity;
        }
        return activity;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.disposables.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        ViewTreeObserver viewTreeObserver;
        super.onDestroyView();
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.rvHeightObserver);
        }
    }

    public final void onDialogShow() {
        Object parent;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2;
        View view3 = getView();
        Object parent2 = null;
        if (view3 != null) {
            parent = view3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            parent2 = view2.getParent();
        }
        if ((parent2 instanceof View) && (view = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2620));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.0EeQ] */
    public final void submitUpdate() {
        BaseAdapter baseAdapter;
        Collection collection;
        List<AIDoubleTopic> mutableList;
        Conversation conversation;
        IMUser iMUser;
        final boolean z;
        RecyclerView recyclerView = this.recyclerView;
        RecyclerView.Adapter adapter = null;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        }
        if ((adapter instanceof C1357505Cw) && (baseAdapter = (BaseAdapter) adapter) != null && (collection = baseAdapter.mItems) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList(collection)) != null) {
            final ArrayList arrayList = new ArrayList();
            for (AIDoubleTopic aIDoubleTopic : mutableList) {
                if (aIDoubleTopic.isSelected()) {
                    C20853116cA c20853116cA = new C20853116cA();
                    c20853116cA.setTopicId(aIDoubleTopic.getTopicId());
                    arrayList.add(c20853116cA);
                }
            }
            if (arrayList == null || arrayList.isEmpty() || (conversation = this.mConversation) == null || (iMUser = this.mBotUser) == null) {
                return;
            }
            PopupToast popupToastShowDoubleBallLoadingToast = DuxToast.showDoubleBallLoadingToast(getActivity(), "");
            ImGroupSettingApi.LIZ.getClass();
            ImGroupSettingApi imGroupSettingApiLIZ = ImGroupSettingApi.Companion.LIZ();
            final long conversationShortId = conversation.getConversationShortId();
            final int i = 2;
            if (this.mode == 1) {
                z = true;
            } else {
                z = false;
            }
            Disposable disposableSubscribe = imGroupSettingApiLIZ.updateAIDoubleTopic(new Object(conversationShortId, i, arrayList, z) { // from class: X.0EeQ

                @SerializedName("conv_short_id")
                public long LIZ;

                @SerializedName("conv_type")
                public int LIZIZ;

                @SerializedName("select_topics")
                public List<? extends C20853116cA> LIZJ;

                @SerializedName("need_hello_msg")
                public boolean LIZLLL;

                public final Object[] LIZ() {
                    return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL)};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C373830EeQ) {
                        return CheckNpe.checkEqual(((C373830EeQ) obj).LIZ(), LIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("AIDoubleTopicUpdateReqBody:%s,%s,%s,%s", LIZ());
                }

                {
                    Intrinsics.checkNotNullParameter(arrayList, "selectTopics");
                    this.LIZ = conversationShortId;
                    this.LIZIZ = i;
                    this.LIZJ = arrayList;
                    this.LIZLLL = z;
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS40S0500000_42(popupToastShowDoubleBallLoadingToast, (PopupToast) this, (AIDoubleTopicDialog) conversation, (Conversation) iMUser, (IMUser) mutableList, (List<AIDoubleTopic>) 2), 55), new AConsumerS129S0100000_42((Function1) new ALambdaS502S0200000_29(popupToastShowDoubleBallLoadingToast, this, 36), 55));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            bindLifecycle(disposableSubscribe);
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            reportSwitchTopics(conversationId, this.inputTopics, mutableList);
        }
    }

    public final void setMBotUser(IMUser iMUser) {
        this.mBotUser = iMUser;
    }

    public final void setMConversation(Conversation conversation) {
        this.mConversation = conversation;
    }

    public final void setMode(int i) {
        this.mode = i;
    }

    private final void bindLifecycle(Disposable disposable) {
        this.disposables.add(disposable);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (C1740710vI2.LJ() == null) {
            IMLog.LIZJ("chat profile more dialog with null activity, skip");
            dismiss();
            return;
        }
        setStyle(1, R.style.__res_0x7f1208a7);
        setStyle(1, R.style.__res_0x7f1208a7);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mConversation = (Conversation) arguments.getSerializable("key_conversation");
            this.mode = arguments.getInt("key_mode");
            AIDoubleTopicResponse aIDoubleTopicResponse = (AIDoubleTopicResponse) arguments.getSerializable("key_topics_response");
            if (aIDoubleTopicResponse != null) {
                this.inputTopics = aIDoubleTopicResponse.getTopics();
            }
            this.mBotUser = (IMUser) arguments.getSerializable("key_bot_user");
        }
        if (this.mBotUser == null || this.inputTopics == null || this.mConversation == null) {
            dismissAllowingStateLoss();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.16c7
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AppCompatDialog appCompatDialog;
                View viewFindViewById;
                BottomSheetBehavior bottomSheetBehaviorFrom;
                this.a.onDialogShow();
                if ((dialogInterface instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialogInterface) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById)) != null) {
                    bottomSheetBehaviorFrom.setSkipCollapsed(true);
                    bottomSheetBehaviorFrom.setFitToContents(true);
                    bottomSheetBehaviorFrom.setPeekHeight(0);
                    bottomSheetBehaviorFrom.setState(3);
                }
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.16c5
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        Activity activityFindActivity = this.a.findActivity();
                        this.a.dismiss();
                        if (this.a.getMode() == 2 && this.a.getMBotUser() != null && this.a.getMConversation() != null) {
                            AIDoubleTopicDialog aIDoubleTopicDialog = this.a;
                            if (aIDoubleTopicDialog.inputTopics != null) {
                                IMUser mBotUser = aIDoubleTopicDialog.getMBotUser();
                                Intrinsics.checkNotNull(mBotUser);
                                Conversation mConversation = this.a.getMConversation();
                                Intrinsics.checkNotNull(mConversation);
                                List<AIDoubleTopic> list = this.a.inputTopics;
                                Intrinsics.checkNotNull(list);
                                aIDoubleTopicDialog.goManagePage(activityFindActivity, mBotUser, mConversation, list, "click_back_keydown");
                            }
                        }
                    }
                    return true;
                }
                return false;
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    public final void updateBtnState(List<AIDoubleTopic> list) {
        List<AIDoubleTopic> list2 = this.inputTopics;
        if (list != null && list2 != null && list2.size() == list.size()) {
            int i = 0;
            boolean z = false;
            boolean z2 = false;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                AIDoubleTopic aIDoubleTopic = (AIDoubleTopic) obj;
                if (aIDoubleTopic.isSelected()) {
                    z2 = true;
                }
                if (aIDoubleTopic.isSelected() != list2.get(i).isSelected()) {
                    z = true;
                }
                i = i2;
            }
            if (this.mode != 1 ? !(!z || !z2) : z2) {
                TextView textView = this.actionBtn;
                if (textView != null) {
                    textView.setEnabled(true);
                }
                TextView textView2 = this.actionBtn;
                if (textView2 != null) {
                    textView2.setAlpha(1.0f);
                    return;
                }
                return;
            }
            TextView textView3 = this.actionBtn;
            if (textView3 != null) {
                textView3.setEnabled(false);
            }
            TextView textView4 = this.actionBtn;
            if (textView4 != null) {
                textView4.setAlpha(0.34f);
            }
        }
    }

    public final void hideUI(boolean z, String str) {
        if (z) {
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hideUI reason=");
            sb.append(str);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        IMUser iMUser = this.mBotUser;
        if (iMUser != null && this.inputTopics != null && this.mConversation != null) {
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, getHeightObserver());
            }
            List<AIDoubleTopic> list = this.inputTopics;
            Intrinsics.checkNotNull(list);
            List<AIDoubleTopic> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
            for (AIDoubleTopic aIDoubleTopic : mutableList) {
                AIDoubleTopic aIDoubleTopic2 = new AIDoubleTopic();
                aIDoubleTopic2.setTopicId(aIDoubleTopic.getTopicId());
                aIDoubleTopic2.setText(aIDoubleTopic.getText());
                aIDoubleTopic2.setSelected(aIDoubleTopic.isSelected());
                arrayList.add(aIDoubleTopic2);
            }
            renderUI(arrayList, iMUser);
            return;
        }
        dismissAllowingStateLoss();
    }

    private final void renderUI(List<AIDoubleTopic> list, IMUser iMUser) {
        ViewGroup.LayoutParams layoutParams;
        if (this.mode == 1) {
            AvatarImageView avatarImageView = this.avatarView;
            if (avatarImageView != null) {
                avatarImageView.setVisibility(0);
            }
            RemoteImageView remoteImageView = this.avatarTag;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(0);
            }
            ImFrescoHelper.LIZ(this.avatarView, C0FXC.LIZIZ(iMUser), "ImFrescoHelper.bindAvatar1");
            C562980Lvp.LIZ(getContext(), this.avatarTag);
            TextView textView = this.tvTitle;
            if (textView != null) {
                textView.setText(R.string.__res_0x7f114097);
            }
            TextView textView2 = this.tvDesc;
            if (textView2 != null) {
                textView2.setText(R.string.__res_0x7f114096);
            }
            ImageView imageView = this.ivBack;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        } else {
            AvatarImageView avatarImageView2 = this.avatarView;
            if (avatarImageView2 != null) {
                avatarImageView2.setVisibility(8);
            }
            RemoteImageView remoteImageView2 = this.avatarTag;
            if (remoteImageView2 != null) {
                remoteImageView2.setVisibility(8);
            }
            ImageView imageView2 = this.ivBack;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            ImageView imageView3 = this.ivBack;
            if (imageView3 != null) {
                Intrinsics.checkNotNull(imageView3);
                Context context = imageView3.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                imageView3.setImageDrawable(C847820X7p.LIZIZ(context, R.drawable.__res_0x7f081841));
            }
            TextView textView3 = this.tvTitle;
            if (textView3 != null) {
                textView3.setText(R.string.__res_0x7f114095);
            }
            TextView textView4 = this.tvTitle;
            if (textView4 != null && (layoutParams = textView4.getLayoutParams()) != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = UExKt.LIZIZ(20);
            }
            TextView textView5 = this.actionBtn;
            if (textView5 != null) {
                textView5.setText("更新对话主题");
            }
            TextView textView6 = this.tvDesc;
            if (textView6 != null) {
                textView6.setText(R.string.__res_0x7f114096);
            }
            ImageView imageView4 = this.ivBack;
            if (imageView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS18S0200000_4(this, iMUser, 194));
            }
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            final AObjectS461S0200000_2 aObjectS461S0200000_2 = new AObjectS461S0200000_2(recyclerView, this, 0);
            BaseAdapter<AIDoubleTopic> baseAdapter = new BaseAdapter<AIDoubleTopic>(aObjectS461S0200000_2) { // from class: X.05Cw
                public final Function2<AIDoubleTopic, Boolean, Boolean> x;

                {
                    Intrinsics.checkNotNullParameter(aObjectS461S0200000_2, "selectCallback");
                    this.x = aObjectS461S0200000_2;
                }

                @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d16ed, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C1298304vq(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    if (viewHolder instanceof C1298304vq) {
                        C1298304vq c1298304vq = (C1298304vq) viewHolder;
                        Object obj = this.mItems.get(i);
                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                        AIDoubleTopic topic = (AIDoubleTopic) obj;
                        Function2<AIDoubleTopic, Boolean, Boolean> selectCallback = this.x;
                        c1298304vq.getClass();
                        Intrinsics.checkNotNullParameter(topic, "topic");
                        Intrinsics.checkNotNullParameter(selectCallback, "selectCallback");
                        c1298304vq.a.setText(topic.getText());
                        ImageView imageView5 = c1298304vq.b;
                        Context context2 = c1298304vq.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        imageView5.setImageDrawable(C847820X7p.LIZIZ(context2, R.drawable.im_bg_member_selected));
                        c1298304vq.b.setSelected(topic.isSelected());
                        View itemView = c1298304vq.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS4S0300000_2(selectCallback, topic, c1298304vq, 102));
                    }
                }
            };
            baseAdapter.setShowFooter(false);
            baseAdapter.setData(list);
            updateBtnState(list);
            recyclerView.setAdapter(baseAdapter);
        }
        TextView textView7 = this.actionBtn;
        if (textView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView7, new ACListenerS40S0100000_2(this, 2621));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1707, viewGroup, false);
        this.tvTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
        this.tvDesc = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._13__res_0x7f0ab684);
        this.actionBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1lv_res_0x7f0ab39c);
        this.avatarView = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_avatar);
        this.avatarTag = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m6d);
        this.recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vp6);
        this.ivBack = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_back);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } else {
            viewGroup2 = null;
        }
        this.bottomSheetContentView = viewGroup2;
        return viewGroup2;
    }

    private final void reportSwitchTopics(String conversationId, List<AIDoubleTopic> list, List<AIDoubleTopic> list2) {
        String str;
        if (list != null && list.size() == list2.size()) {
            int i = 0;
            for (Object obj : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                AIDoubleTopic aIDoubleTopic = (AIDoubleTopic) obj;
                AIDoubleTopic aIDoubleTopic2 = list.get(i);
                if (aIDoubleTopic.getTopicId() == aIDoubleTopic2.getTopicId() && !Intrinsics.areEqual(aIDoubleTopic, aIDoubleTopic2)) {
                    String str2 = C1848800y6N.LIZ;
                    String topicId = String.valueOf(aIDoubleTopic.getTopicId());
                    if (aIDoubleTopic.isSelected()) {
                        str = "open";
                    } else {
                        str = "close";
                    }
                    Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                    Intrinsics.checkNotNullParameter(topicId, "topicId");
                    HashMap map = new HashMap();
                    map.put("conversation_id", conversationId);
                    map.put("chat_type", "group");
                    map.put("enter_from", "chat_setting");
                    map.put("topic_id", topicId);
                    map.put("to_status", str);
                    C1866710yZG.LJFF("switch_group_topic_status", map);
                }
                i = i2;
            }
        }
    }

    public final void goManagePage(Activity activity, IMUser iMUser, Conversation conversation, List<AIDoubleTopic> list, String str) {
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("goManagePage,source=");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C20852316c2 c20852316c2 = new C20852316c2();
        String aiDoubleSecUid = iMUser.getAiDoubleSecUid();
        String str2 = "";
        if (aiDoubleSecUid == null) {
            aiDoubleSecUid = "";
        }
        c20852316c2.LIZ = aiDoubleSecUid;
        String aiDoubleAscriptionSecUid = iMUser.getAiDoubleAscriptionSecUid();
        if (aiDoubleAscriptionSecUid != null) {
            str2 = aiDoubleAscriptionSecUid;
        }
        c20852316c2.LIZIZ = str2;
        String conversationId = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        c20852316c2.LIZJ = conversationId;
        c20852316c2.LIZLLL = "chat_setting";
        c20852316c2.LJ = list;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AIDoubleManageDialog(activity, c20852316c2));
    }
}
