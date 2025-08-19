package com.ss.android.ugc.aweme.im.business.chat.root.components.common.notice;

import X.AbstractC1719350uja;
import X.AbstractC572210MPo;
import X.C09DG;
import X.C09DI;
import X.C1719360ujb;
import X.InterfaceC1725570utc;
import Y.AConsumerS121S0100000_34;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.LocalMessageApi;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes29.dex */
public final class GroupFirstInNoticeComponent extends AbstractC1719350uja implements InterfaceC1725570utc {
    public static final /* synthetic */ int j = 0;
    public final String g;
    public Disposable h;
    public final Lazy i;

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // X.InterfaceC1725570utc
    public final int getPriority() {
        return UserPublishActiveness.INVALID_VALUE;
    }

    @Override // X.AbstractC1719350uja, com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1725570utc
    public final boolean yC(C09DI params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public GroupFirstInNoticeComponent(C1719360ujb c1719360ujb, String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.g = conversationId;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(674));
        this.i = lazy;
        LocalMessageApi localMessageApi = c1719360ujb.LIZ;
        if (localMessageApi != null) {
            localMessageApi.regInsertNotice2MsgListReq(this);
        }
        HashSet hashSet = (HashSet) lazy.getValue();
        hashSet.add(new AbstractC572210MPo() { // from class: X.0MPp
            @Override // X.AbstractC572210MPo
            public final String LIZ() {
                return "GroupMuteGuideNoticeDelegate";
            }

            @Override // X.AbstractC572210MPo
            @Deprecated(message = "复用原本的本地标记逻辑")
            public final void LIZJ(Conversation conversation) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
            }

            @Override // X.AbstractC572210MPo
            public final void LJ(SystemContent.Key key, FragmentActivity activity) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // X.AbstractC572210MPo
            @Deprecated(message = "复用原本的本地标记逻辑")
            public final boolean LJFF(Conversation conversation) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                return true;
            }

            @Override // X.AbstractC572210MPo
            public final void LIZIZ(Conversation conversation) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                if (GroupConfigsManager.LJIIJ(conversation)) {
                    C1754270vdu.LIZLLL().LJJIJ(conversation);
                }
            }

            @Override // X.AbstractC572210MPo
            public final Boolean LIZLLL(SystemContent.Key key, FragmentActivity activity) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(activity, "activity");
                return Boolean.FALSE;
            }
        });
        hashSet.add(new AbstractC572210MPo() { // from class: X.0MPn
            @Override // X.AbstractC572210MPo
            public final String LIZ() {
                return "GroupSetAvatarNoticeDelegate";
            }

            @Override // X.AbstractC572210MPo
            public final boolean LJFF(Conversation conversation) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                if (GroupConfigsManager.LJJLIIIJLLLLLLLZ(conversation) && super.LJFF(conversation)) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC572210MPo
            public final void LIZIZ(Conversation conversation) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                SystemContent systemContent = new SystemContent();
                systemContent.setType(9996);
                systemContent.setTips(C0FEA.LIZ(R.string.__res_0x7f1140bb));
                SystemContent.Key key = new SystemContent.Key();
                key.setAction(4);
                key.setLink("//im/group/avatar_preview");
                key.setKey(ProfileManager.VERSION);
                key.setName(C0FEA.LIZ(R.string.__res_0x7f1140ba));
                key.setExtra(MapsKt__MapsKt.mapOf(new Pair("conversation_short_id", String.valueOf(conversation.getConversationShortId())), new Pair("conversation_id", conversation.getConversationId())));
                systemContent.setTemplate(new SystemContent.Key[]{key});
                InterfaceC557060LmH.LIZ.getClass();
                C0MPA.LIZ();
                Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                builderLIZ.conversation(conversation);
                builderLIZ.content(GsonUtil.LJIIJJI(systemContent));
                builderLIZ.msgType(1);
                Message messageBuild = builderLIZ.build();
                messageBuild.setMsgStatus(5);
                messageBuild.putLocalCache(-1, Boolean.TRUE);
                C1736770vBg.LIZ(messageBuild, null, null, null);
            }

            @Override // X.AbstractC572210MPo
            public final Boolean LIZLLL(SystemContent.Key key, FragmentActivity activity) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(activity, "activity");
                String link = key.getLink();
                if (link == null) {
                    return null;
                }
                return Boolean.valueOf(StringsKt__StringsJVMKt.startsWith$default(link, "//im/group/avatar_preview", false, 2, null));
            }

            @Override // X.AbstractC572210MPo
            public final void LJ(SystemContent.Key key, FragmentActivity activity) {
                String str;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(activity, "activity");
                Map<String, String> extra = key.getExtra();
                if (extra != null && (str = extra.get("conversation_id")) != null) {
                    C1754270vdu.LJFF().LJJJJLI(activity, str);
                }
            }
        });
    }

    @Override // X.InterfaceC1725570utc
    public final void Jx0(C09DI params, C09DG callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.h = Observable.timer(500L, TimeUnit.MILLISECONDS).observeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS121S0100000_34(new ALambdaS897S0100000_13(this, 407), 61));
    }
}
