package com.ss.android.ugc.aweme.im.sdk.detail;

import X.C0XKR;
import X.C1723450uqC;
import X.C1831180xdx;
import Y.ATListenerS642S0100000_36;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.half.HalfGroupChatProfileFragment2;
import com.ss.android.ugc.aweme.im.sdk.detail.GroupManagerContainerFragment;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupManagerContainerFragment extends DialogFragment implements SceneInterface {
    public static final C1831180xdx Companion = new Object() { // from class: X.0xdx
    };
    public Callback<Object> mCallback;
    public Callback<Object> mCallbackForLeftTitleClick;
    public Conversation mConversation;
    public String mConversationId;
    public boolean mLiveHalfScreen;
    public int originHeight;

    private final int initResLayout() {
        return R.layout.__res_0x7f0d18a2;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/detail/GroupManagerContainerFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "GroupManagerContainerFragment";
    }

    public final int getOriginHeight() {
        return this.originHeight;
    }

    private final void initListener() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0xcK
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
                    Window window2;
                    if (i == 4) {
                        FragmentActivity activity = this.a.getActivity();
                        if (activity != null && (window2 = activity.getWindow()) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = null;
                        }
                        if (!NoDoubleClickUtils.LIZ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, 100L)) {
                            this.a.handleBackPressedEvent(keyEvent);
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
            });
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new ATListenerS642S0100000_36(this, 1));
        }
    }

    public final void addFragment() {
        String string;
        Bundle arguments = getArguments();
        String conversationId = null;
        if (arguments != null) {
            string = arguments.getString("enter_from");
        } else {
            string = null;
        }
        HalfGroupChatProfileFragment2 halfGroupChatProfileFragment2 = new HalfGroupChatProfileFragment2(this.mCallbackForLeftTitleClick);
        Bundle bundle = new Bundle();
        Conversation conversation = this.mConversation;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        }
        bundle.putString("conversation_id", conversationId);
        bundle.putString("enter_from", string);
        bundle.putInt("fragment_container", R.id.k9y);
        bundle.putBoolean("live_half_screen", this.mLiveHalfScreen);
        halfGroupChatProfileFragment2.setArguments(bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        if (Intrinsics.areEqual(string, "live_room_direct")) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.__res_0x7f0101a2, R.anim.__res_0x7f0101a3);
        } else {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.__res_0x7f0101b7, R.anim.__res_0x7f0101b8);
        }
        fragmentTransactionBeginTransaction.add(R.id.k9y, halfGroupChatProfileFragment2, "detailFragment");
        fragmentTransactionBeginTransaction.addToBackStack("detailFragment");
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        String string;
        int screenHeight;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
            attributes.gravity = 80;
            attributes.width = -1;
            Bundle arguments = getArguments();
            if (arguments != null) {
                string = arguments.getString("enter_from");
            } else {
                string = null;
            }
            if (this.mLiveHalfScreen) {
                if (Intrinsics.areEqual(string, "live_room_direct")) {
                    window.setWindowAnimations(R.style.__res_0x7f120895);
                } else {
                    window.setWindowAnimations(R.style.__res_0x7f1208e0);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mLiveHalfScreen value is ");
            sb.append(this.mLiveHalfScreen);
            sb.append(' ');
            IMLog.i("GroupManagerContainerFragment", StringBuilderCache.release(sb));
            if (this.mLiveHalfScreen) {
                screenHeight = (int) ((UIUtils.getScreenWidth(window.getContext()) * 472.0f) / 375.0f);
            } else {
                screenHeight = (int) (ScreenUtils.getScreenHeight(getActivity()) - C0XKR.LIZLLL(getActivity()));
            }
            attributes.height = screenHeight;
            window.setAttributes(attributes);
            this.originHeight = attributes.height;
        }
    }

    public final void setCallback(Callback<Object> callback) {
        this.mCallback = callback;
    }

    public final void setLeftClickCallback(Callback<Object> callback) {
        this.mCallbackForLeftTitleClick = callback;
    }

    public final void setOriginHeight(int i) {
        this.originHeight = i;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setSoftInputMode(48);
        }
        return dialogOnCreateDialog;
    }

    public final void handleBackPressedEvent(KeyEvent keyEvent) {
        if (getChildFragmentManager().getBackStackEntryCount() > 1) {
            FragmentManager.BackStackEntry backStackEntryAt = getChildFragmentManager().getBackStackEntryAt(getChildFragmentManager().getBackStackEntryCount() - 1);
            Intrinsics.checkNotNullExpressionValue(backStackEntryAt, "getBackStackEntryAt(...)");
            Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(backStackEntryAt.getName());
            if (fragmentFindFragmentByTag != null) {
                fragmentFindFragmentByTag.getView();
            }
            FragmentManager childFragmentManager = getChildFragmentManager();
            if (childFragmentManager != null) {
                childFragmentManager.popBackStack();
                return;
            }
            return;
        }
        if (this.mLiveHalfScreen) {
            Callback<Object> callback = this.mCallback;
            if (callback != null) {
                callback.run(null);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleBackPressedEvent mCallback is null, liveHalfScreen: ");
                sb.append(this.mLiveHalfScreen);
                IMLog.i("GroupManagerContainerFragment", StringBuilderCache.release(sb));
            }
            dismiss();
            return;
        }
        FragmentManager childFragmentManager2 = getChildFragmentManager();
        if (childFragmentManager2 != null) {
            childFragmentManager2.findFragmentById(R.id.k9y);
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isOutOfBounds(android.view.MotionEvent r7) {
        /*
            r6 = this;
            r5 = 1
            if (r7 != 0) goto L4
            return r5
        L4:
            float r0 = r7.getX()
            int r4 = (int) r0
            float r0 = r7.getY()
            int r3 = (int) r0
            android.app.Dialog r0 = r6.getDialog()
            if (r0 == 0) goto L49
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L49
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)
            if (r2 == 0) goto L4a
            int r0 = r2.getLeft()
        L24:
            if (r4 < r0) goto L42
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r2 == 0) goto L45
            int r0 = r2.getRight()
        L2f:
            if (r4 > r0) goto L42
            if (r2 == 0) goto L43
            int r0 = r2.getTop()
        L37:
            if (r3 < r0) goto L42
            if (r2 == 0) goto L3f
            int r1 = r2.getBottom()
        L3f:
            if (r3 > r1) goto L42
            r5 = 0
        L42:
            return r5
        L43:
            r0 = 0
            goto L37
        L45:
            r0 = 2147483647(0x7fffffff, float:NaN)
            goto L2f
        L49:
            r2 = 0
        L4a:
            r0 = 0
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.detail.GroupManagerContainerFragment.isOutOfBounds(android.view.MotionEvent):boolean");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("enter_from")) != null) {
            int iHashCode = string.hashCode();
            if (iHashCode != -996327889) {
                if (iHashCode != 632195322) {
                    if (iHashCode != 1008971912 || !string.equals("live_song")) {
                        return;
                    }
                } else if (!string.equals("live_room_direct")) {
                    return;
                }
            } else if (!string.equals("live_room_new")) {
                return;
            }
            setStyle(0, R.style.__res_0x7f120873);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mConversation = (Conversation) arguments.getSerializable("conversation");
            this.mConversationId = arguments.getString("conversation_id");
            this.mLiveHalfScreen = arguments.getBoolean("live_half_screen");
        }
        if (this.mConversation == null) {
            if (this.mConversationId == null) {
                handleBackPressedEvent(new KeyEvent(1, 4));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCreate, argument params:conversation: ");
                sb.append(this.mConversation);
                sb.append(", conversationId: ");
                sb.append(this.mConversationId);
                sb.append(", liveHalfScreen: ");
                sb.append(this.mLiveHalfScreen);
                IMLog.i("GroupManagerContainerFragment", StringBuilderCache.release(sb));
                return;
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.mConversationId);
            if (conversationLJII != null && !conversationLJII.isDeleted()) {
                this.mConversation = conversationLJII;
                addFragment();
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onCreate getConversation result is: ");
                sb2.append(this.mConversation);
                IMLog.i("GroupManagerContainerFragment", StringBuilderCache.release(sb2));
                C1723450uqC.LIZ().LJIIIIZZ(this.mConversationId, new IRequestListener<Conversation>() { // from class: X.0xdw
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("getConversationAsync onFailure: ");
                        sb3.append(iMError);
                        IMLog.e("GroupManagerContainerFragment", StringBuilderCache.release(sb3));
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Conversation conversation) {
                        Conversation conversation2 = conversation;
                        if (conversation2 != null && !conversation2.isDeleted()) {
                            GroupManagerContainerFragment groupManagerContainerFragment = this.a;
                            groupManagerContainerFragment.mConversation = conversation2;
                            groupManagerContainerFragment.addFragment();
                        } else {
                            final GroupManagerContainerFragment groupManagerContainerFragment2 = this.a;
                            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                            String str = groupManagerContainerFragment2.mConversationId;
                            Intrinsics.checkNotNull(str);
                            c20433414qfLIZ.LJJ(Long.parseLong(str), new IRequestListener<Conversation>() { // from class: X.0xdv
                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onFailure(IMError iMError) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("getConversationInfo onFailure: ");
                                    sb3.append(iMError);
                                    IMLog.e("GroupManagerContainerFragment", StringBuilderCache.release(sb3));
                                }

                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onSuccess(Conversation conversation3) {
                                    Conversation conversation4 = conversation3;
                                    if (conversation4 != null) {
                                        GroupManagerContainerFragment groupManagerContainerFragment3 = groupManagerContainerFragment2;
                                        groupManagerContainerFragment3.mConversation = conversation4;
                                        groupManagerContainerFragment3.addFragment();
                                    } else {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("getConversationInfo onSuccess but result: ");
                                        sb3.append(this);
                                        IMLog.i("GroupManagerContainerFragment", StringBuilderCache.release(sb3));
                                    }
                                }
                            }, str);
                        }
                    }
                });
            }
        } else {
            addFragment();
        }
        initListener();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, initResLayout(), viewGroup, false);
    }
}
