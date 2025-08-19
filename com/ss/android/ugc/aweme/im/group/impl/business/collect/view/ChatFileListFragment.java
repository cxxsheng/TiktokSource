package com.ss.android.ugc.aweme.im.group.impl.business.collect.view;

import X.AbstractC1846960y3P;
import X.AbstractC1866010yY8;
import X.C041U;
import X.C0MPA;
import X.C1723450uqC;
import X.C1846880y3H;
import X.C1846890y3I;
import X.C20437114rG;
import X.C2082207yz;
import X.C557020LmD;
import X.C817760Vvn;
import X.InterfaceC1512505pI;
import X.InterfaceC549900Laj;
import X.InterfaceC557060LmH;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.view.ChatFileListFragment;
import com.ss.android.ugc.aweme.im.group.impl.service.sub.CollectServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileSourceInfo;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class ChatFileListFragment extends AbstractC1866010yY8 implements InterfaceC549900Laj {
    public static final /* synthetic */ int n = 0;
    public DmtStatusView e;
    public String g;
    public boolean h;
    public long j;
    public boolean k;
    public final C557020LmD f = new C557020LmD();
    public String l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f10605m = "";

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "ChatFileListFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/group/impl/business/collect/view/ChatFileListFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ChatFileListFragment";
    }

    @Override // X.InterfaceC549900Laj
    public final String q7() {
        return "chat_files";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    public final void JV() {
        if (this.j <= 0) {
            DmtStatusView dmtStatusView = this.e;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView = null;
            }
            dmtStatusView.showLoading();
        } else {
            this.f.showLoadMoreLoading();
        }
        if (this.h) {
            return;
        }
        this.h = true;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new ChatFileListFragment$getFileList$1(this, null), 3, null);
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    @Override // X.InterfaceC549900Laj
    public final void setEnterFrom(String mEnterFrom) {
        Intrinsics.checkNotNullParameter(mEnterFrom, "mEnterFrom");
        this.l = mEnterFrom;
    }

    @Override // X.InterfaceC549900Laj
    public final void setEnterMethod(String mEnterMethod) {
        Intrinsics.checkNotNullParameter(mEnterMethod, "mEnterMethod");
        this.f10605m = mEnterMethod;
    }

    public final void KV(int i) {
        if (i >= 0 && i < this.f.mItems.size()) {
            if (this.f.mItems.size() > 1) {
                this.f.mItems.remove(i);
                this.f.notifyItemRemoved(i);
                return;
            }
            this.f.setData(new ArrayList());
            DmtStatusView dmtStatusView = this.e;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView = null;
            }
            dmtStatusView.showEmpty();
        }
    }

    @Subscribe
    public final void unCollectedFile(C2082207yz event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<T> list = this.f.mItems;
        Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((FileContent) it.next()).getFileId(), event.LIZIZ)) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        KV(i);
    }

    public final Message IV(FileContent fileContent) {
        long conversationShortId;
        String string;
        Long messageSenderUid;
        Long serverMessageId;
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.msgType(150);
        builderLIZ.content(GsonProtectorUtils.toJson(new Gson(), fileContent));
        builderLIZ.LIZ.conversationId = this.g;
        Message messageBuild = builderLIZ.build();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.g);
        long jLongValue = 0;
        if (conversationLJII != null) {
            conversationShortId = conversationLJII.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        messageBuild.setConversationShortId(conversationShortId);
        FileSourceInfo fileSourceInfo = fileContent.getFileSourceInfo();
        if (fileSourceInfo != null && (serverMessageId = fileSourceInfo.getServerMessageId()) != null) {
            jLongValue = serverMessageId.longValue();
        }
        messageBuild.setMsgId(jLongValue);
        messageBuild.setMsgStatus(2);
        FileSourceInfo fileSourceInfo2 = fileContent.getFileSourceInfo();
        if (fileSourceInfo2 != null && (messageSenderUid = fileSourceInfo2.getMessageSenderUid()) != null) {
            messageBuild.setSender(messageSenderUid.longValue());
        }
        Map<String, String> ext = messageBuild.getExt();
        Intrinsics.checkNotNullExpressionValue(ext, "getExt(...)");
        ext.put("a:msg_friend_album_status", ProfileManager.VERSION);
        Map<String, String> ext2 = messageBuild.getExt();
        Intrinsics.checkNotNullExpressionValue(ext2, "getExt(...)");
        Long creatorUid = fileContent.getCreatorUid();
        if (creatorUid == null || (string = creatorUid.toString()) == null) {
            string = "";
        }
        ext2.put("a:msg_friend_album_creator", string);
        Intrinsics.checkNotNull(messageBuild);
        return messageBuild;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        AbstractC1846960y3P abstractC1846960y3P;
        String string;
        String string2;
        int i;
        String string3;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        if (ImSafeGroupBigFontSetting.LIZ()) {
            abstractC1846960y3P = C1846890y3I.LIZ;
        } else {
            abstractC1846960y3P = C1846880y3H.LIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(ZoomUtils.LJIILJJIL(fragmentActivityRequireActivity, abstractC1846960y3P)), R.layout.__res_0x7f0d1a90, viewGroup, false);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("enter_from")) == null) {
            string = "";
        }
        this.l = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string3 = arguments2.getString("enter_method")) != null) {
            str = string3;
        }
        this.f10605m = str;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dfl);
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        recyclerView.setAdapter(this.f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dfo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Bundle arguments3 = getArguments();
        DmtStatusView dmtStatusView = null;
        if (arguments3 != null) {
            string2 = arguments3.getString("conversation_id");
        } else {
            string2 = null;
        }
        this.g = string2;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        DmtStatusView dmtStatusView2 = this.e;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView2 = null;
        }
        View viewInflate = LayoutInflater.from(dmtStatusView2.getContext()).inflate(R.layout.__res_0x7f0d1c4c, (ViewGroup) null);
        if (viewInflate != null) {
            AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.niz);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2_k_res_0x7f0abdf8);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2_j_res_0x7f0abdf7);
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(R.drawable.im_ic_folder_start);
            }
            if (textView != null) {
                textView.setText(C817760Vvn.LJFF(R.string.__res_0x7f11453e));
            }
            if (textView2 != null) {
                if (Intrinsics.areEqual(CollectServiceImpl.LJIILJJIL(this.g), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(GroupRole.OWNER.getValue()), Integer.valueOf(GroupRole.MANAGER.getValue())}))) {
                    i = R.string.__res_0x7f1145d9;
                } else {
                    i = R.string.__res_0x7f114416;
                }
                textView2.setText(C817760Vvn.LJFF(i));
            }
        }
        Intrinsics.checkNotNull(viewInflate);
        DmtStatusView dmtStatusView3 = this.e;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView3 = null;
        }
        Context context = dmtStatusView3.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        builderCreateDefaultBuilder.setEmptyView(new C041U(context, viewInflate));
        builderCreateDefaultBuilder.useDefaultLoadingView();
        DmtStatusView dmtStatusView4 = this.e;
        if (dmtStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView = dmtStatusView4;
        }
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        C557020LmD c557020LmD = this.f;
        c557020LmD.y = this.g;
        c557020LmD.x = new ALambdaS897S0100000_13(this, 463);
        this.f.o = new InterfaceC1512505pI() { // from class: X.0Lm8
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                ChatFileListFragment chatFileListFragment = this.a;
                if (chatFileListFragment.k) {
                    chatFileListFragment.JV();
                }
            }
        };
        JV();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
