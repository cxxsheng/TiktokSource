package com.ss.android.ugc.aweme.im.sdk.chatprofile.half;

import X.AbstractC1754990vf4;
import X.C1723450uqC;
import X.C1754620veT;
import X.C1755170vfM;
import X.C1831130xds;
import X.C1838840xqJ;
import X.C398880Fdj;
import X.InterfaceC1847080y3b;
import X.InterfaceC398910Fdm;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.GroupChatBlockWrapper;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.half.HalfGroupChatProfileFragment2;
import com.ss.android.ugc.aweme.im.sdk.detail.api.BaseGroupChatDetailFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.internal.UserActiveStatusRepository;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class HalfGroupChatProfileFragment2 extends BaseGroupChatDetailFragment {
    public static final C1831130xds Companion = new Object() { // from class: X.0xds
    };
    public GroupChatBlockWrapper blockWrapper;
    public final Callback<Object> callback;
    public Conversation mConversation;
    public AbstractC1754990vf4 mConversationModel;
    public int mFragmentContainer;
    public final Lazy mGroupActionList$delegate;
    public boolean mLiveHalfScreen;
    public final Lazy mParentFragmentHeight$delegate;
    public final Lazy mTitleBar$delegate;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String mConversationId = "";

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.api.BaseGroupChatDetailFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/chatprofile/half/HalfGroupChatProfileFragment2";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.api.BaseGroupChatDetailFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "HalfGroupChatProfileFragment2";
    }

    public final int initLayoutRes() {
        return R.layout.__res_0x7f0d1816;
    }

    public final Callback<Object> getCallback() {
        return this.callback;
    }

    public final int getMFragmentContainer() {
        return this.mFragmentContainer;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final LinearLayout getMGroupActionList() {
        return (LinearLayout) this.mGroupActionList$delegate.getValue();
    }

    private final ImTextTitleBar getMTitleBar() {
        return (ImTextTitleBar) this.mTitleBar$delegate.getValue();
    }

    public final int getMParentFragmentHeight() {
        return ((Number) this.mParentFragmentHeight$delegate.getValue()).intValue();
    }

    private final void afterGetConversation() {
        Window window;
        initViews();
        initTitleBar();
        Fragment parentFragment = getParentFragment();
        Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
        Dialog dialog = ((DialogFragment) parentFragment).getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(48);
        }
    }

    private final void initTitleBar() {
        FragmentManager childFragmentManager;
        getMTitleBar().setTitle("聊天信息");
        getMTitleBar().setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0xdr
            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                HalfGroupChatProfileFragment2 halfGroupChatProfileFragment2 = this.LIZ;
                if (halfGroupChatProfileFragment2.mLiveHalfScreen) {
                    Callback<Object> callback = halfGroupChatProfileFragment2.getCallback();
                    if (callback != null) {
                        callback.run(null);
                    }
                    DialogFragment dialogFragment = (DialogFragment) this.LIZ.getParentFragment();
                    if (dialogFragment != null) {
                        dialogFragment.dismiss();
                        return;
                    }
                    return;
                }
                FragmentActivity activity = halfGroupChatProfileFragment2.getActivity();
                if (activity == null) {
                    return;
                }
                activity.finish();
            }
        });
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null && (childFragmentManager = parentFragment.getChildFragmentManager()) != null) {
            addBackStackListener(childFragmentManager);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        AbstractC1754990vf4 abstractC1754990vf4 = this.mConversationModel;
        if (abstractC1754990vf4 != null) {
            abstractC1754990vf4.LJIIL();
        }
        UserActiveStatusRepository userActiveStatusRepositoryLJIIZILJ = UserActiveStatusManager.LJIIZILJ();
        Disposable disposable = userActiveStatusRepositoryLJIIZILJ.LJIIIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        userActiveStatusRepositoryLJIIZILJ.LJIIIZ = null;
        EventBusWrapper.unregister(this);
        GroupChatBlockWrapper groupChatBlockWrapper = this.blockWrapper;
        if (groupChatBlockWrapper != null) {
            groupChatBlockWrapper.LIZJ();
        }
    }

    private final void initViews() {
        String conversationId;
        if (this.mLiveHalfScreen) {
            getMTitleBar().LIZ();
        }
        Conversation conversation = this.mConversation;
        if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
            conversationId = this.mConversationId;
        }
        if (conversationId.length() > 0) {
            C398880Fdj c398880Fdj = new C398880Fdj();
            c398880Fdj.LIZIZ = this;
            c398880Fdj.LIZJ = conversationId;
            c398880Fdj.LJ = new C1755170vfM();
            c398880Fdj.LIZJ(GroupChatBlockWrapper.FROM.HALF_PROFILE);
            InterfaceC398910Fdm processor = C1838840xqJ.LIZIZ.LJFF().LJIJJLI(conversationId);
            Intrinsics.checkNotNull(processor, "null cannot be cast to non-null type com.bd.im.model.group.setting.IBlockProcessor<com.ss.android.ugc.aweme.im.sdk.chatprofile.block.section.GroupChatProfileRootSection>");
            Intrinsics.checkNotNullParameter(processor, "processor");
            c398880Fdj.LIZLLL = processor;
            c398880Fdj.LIZIZ("half_live", Boolean.TRUE);
            GroupChatBlockWrapper groupChatBlockWrapperLIZ = c398880Fdj.LIZ();
            this.blockWrapper = groupChatBlockWrapperLIZ;
            View viewLIZIZ = groupChatBlockWrapperLIZ.LIZIZ(getMGroupActionList());
            if (viewLIZIZ != null) {
                getMGroupActionList().addView(viewLIZIZ);
            }
        }
    }

    public final void initParamsAndUi() {
        String conversationId;
        Conversation conversation;
        Conversation conversation2;
        String conversationId2;
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null) {
            this.mConversation = (Conversation) arguments.getSerializable("conversation");
            String string = arguments.getString("conversation_id");
            if (string == null) {
                string = "";
            }
            this.mConversationId = string;
            this.mLiveHalfScreen = arguments.getBoolean("live_half_screen");
            this.mFragmentContainer = arguments.getInt("fragment_container");
        }
        if (this.mConversation == null && this.mConversationId.length() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreate, argument params:conversation: ");
            sb.append(this.mConversation);
            sb.append(", conversationId: ");
            sb.append(this.mConversationId);
            sb.append(", liveHalfScreen: ");
            sb.append(this.mLiveHalfScreen);
            IMLog.i("GroupChatDetailFragment", StringBuilderCache.release(sb));
            return;
        }
        if (this.mConversation == null) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.mConversationId);
            if (conversationLJII != null) {
                this.mConversation = conversationLJII;
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onCreate getConversation result is: ");
                sb2.append(this.mConversation);
                IMLog.i("GroupChatDetailFragment", StringBuilderCache.release(sb2));
                C1723450uqC.LIZ().LJIIIIZZ(this.mConversationId, new IRequestListener<Conversation>() { // from class: X.0xdt
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("getConversationAsync onFailure: ");
                        sb3.append(iMError);
                        IMLog.e("GroupChatDetailFragment", StringBuilderCache.release(sb3));
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Conversation conversation3) {
                        Conversation conversation4 = conversation3;
                        if (conversation4 != null) {
                            this.a.mConversation = conversation4;
                            return;
                        }
                        final HalfGroupChatProfileFragment2 halfGroupChatProfileFragment2 = this.a;
                        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                        String str2 = halfGroupChatProfileFragment2.mConversationId;
                        c20433414qfLIZ.LJJ(Long.parseLong(str2), new IRequestListener<Conversation>() { // from class: X.0xdu
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("getConversationInfo onFailure: ");
                                sb3.append(iMError);
                                IMLog.e("GroupChatDetailFragment", StringBuilderCache.release(sb3));
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(Conversation conversation5) {
                                Conversation conversation6 = conversation5;
                                if (conversation6 != null) {
                                    halfGroupChatProfileFragment2.mConversation = conversation6;
                                    return;
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("getConversationInfo onSuccess but result: ");
                                sb3.append(this);
                                IMLog.i("GroupChatDetailFragment", StringBuilderCache.release(sb3));
                            }
                        }, str2);
                    }
                });
            }
        }
        Conversation conversation3 = this.mConversation;
        String conversationId3 = null;
        if (conversation3 == null || (conversationId = conversation3.getConversationId()) == null || conversationId.length() == 0 || (((conversation = this.mConversation) != null && !conversation.isMember()) || ((conversation2 = this.mConversation) != null && conversation2.isDissolved()))) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("group invalid id = ");
            Conversation conversation4 = this.mConversation;
            if (conversation4 != null) {
                conversationId3 = conversation4.getConversationId();
            }
            sb3.append(conversationId3);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb3));
            DialogFragment dialogFragment = (DialogFragment) getParentFragment();
            if (dialogFragment != null) {
                dialogFragment.dismiss();
                return;
            }
            return;
        }
        Conversation conversation5 = this.mConversation;
        if (conversation5 != null && (conversationId2 = conversation5.getConversationId()) != null) {
            str = conversationId2;
        }
        this.mConversationModel = C1754620veT.LIZ(str);
        afterGetConversation();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public final void setMFragmentContainer(int i) {
        this.mFragmentContainer = i;
    }

    public HalfGroupChatProfileFragment2(Callback<Object> callback) {
        this.callback = callback;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.mParentFragmentHeight$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS857S0100000_26(this, 350));
        this.mTitleBar$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 440));
        this.mGroupActionList$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 439));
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
        initParamsAndUi();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, initLayoutRes(), viewGroup, false);
    }
}
