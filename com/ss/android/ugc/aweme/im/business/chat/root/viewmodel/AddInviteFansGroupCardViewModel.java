package com.ss.android.ugc.aweme.im.business.chat.root.viewmodel;

import X.C09DG;
import X.C09DH;
import X.C09DI;
import X.C1750140vXF;
import X.C1754050vdY;
import X.C568800MCl;
import X.InterfaceC1725570utc;
import Y.ACallableS2S1001000_34;
import Y.AContinuationS679S0100000_34;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.abtest.IMFansGroupCardHideSettings;
import com.ss.android.ugc.aweme.im.abtest.IMRedundantNoticeOffline;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig;
import com.ss.android.ugc.aweme.im.sdk.servicechat.ServiceChatManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AddInviteFansGroupCardViewModel extends ViewModel implements InterfaceC1725570utc, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int d = 0;
    public boolean a;
    public String b = "";
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(415));

    @Override // X.InterfaceC1725570utc
    public final int getPriority() {
        return 4;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        ((LiveData) this.c.getValue()).setValue(null);
    }

    @Override // X.InterfaceC1725570utc
    public final boolean yC(C09DI params) {
        C09DH c09dh;
        IMUser iMUser;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(params, "params");
        if (IMRedundantNoticeOffline.LIZ()) {
            return false;
        }
        IMUser singleChatFromUser = params.LIZ.getSingleChatFromUser();
        if (ServiceChatManager.LIZLLL(singleChatFromUser)) {
            return false;
        }
        if (singleChatFromUser != null) {
            C1750140vXF c1750140vXF = C1750140vXF.LIZ;
            if (C1750140vXF.LIZJ(singleChatFromUser.getRoleIds())) {
                return false;
            }
        }
        if ((params instanceof C09DH) && (iMUser = (c09dh = (C09DH) params).LIZLLL) != null) {
            IPrivateConfig.LIZ.getClass();
            if (Math.max(iMUser.getFansCount(), iMUser.getMaxFollowerCount()) >= 10000 && !C568800MCl.LJII(c09dh.LIZLLL.getUid()) && !((Boolean) IMFansGroupCardHideSettings.LIZ.getValue()).booleanValue()) {
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                String str = this.b;
                c1754050vdYLJ.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key_fans_group_can_show_");
                sb.append(str);
                if ((!c1754050vdYLJ.LIZ.getBoolean(StringBuilderCache.release(sb), false)) && !c09dh.LIZLLL.isBlocked()) {
                    List<Message> list = c09dh.LIZIZ;
                    if (list != null) {
                        Iterator<Message> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Message next = it.next();
                            if (!next.isSelf() && next.getMsgType() != 103 && next.getMsgType() != 70) {
                                this.a = true;
                                break;
                            }
                        }
                    }
                    if (this.a) {
                        C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
                        String str2 = this.b;
                        c1754050vdYLJ2.getClass();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("has_friend_msg");
                        sb2.append(str2);
                        c1754050vdYLJ2.LIZ.storeBoolean(StringBuilderCache.release(sb2), true);
                    } else {
                        C1754050vdY c1754050vdYLJ3 = C1754050vdY.LJ();
                        String str3 = this.b;
                        c1754050vdYLJ3.getClass();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("has_friend_msg");
                        sb3.append(str3);
                        this.a = c1754050vdYLJ3.LIZ.getBoolean(StringBuilderCache.release(sb3), false);
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("hasFriendMessage  is ");
                    sb4.append(this.a);
                    IMLog.i(StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("params.user.followStatus   is ");
                    IMUser iMUser2 = c09dh.LIZLLL;
                    if (iMUser2 != null) {
                        numValueOf = Integer.valueOf(iMUser2.getFollowStatus());
                    } else {
                        numValueOf = null;
                    }
                    sb5.append(numValueOf);
                    IMLog.i(StringBuilderCache.release(sb5));
                    return !this.a;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC1725570utc
    public final void Jx0(C09DI params, C09DG callback) {
        String secUid;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (params instanceof C09DH) {
            IMUser iMUser = ((C09DH) params).LIZLLL;
            if (iMUser != null) {
                secUid = iMUser.getSecUid();
            } else {
                secUid = null;
            }
            ALambdaS507S0200000_34 aLambdaS507S0200000_34 = new ALambdaS507S0200000_34(this, callback, 88);
            ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
            ImTask.callInBackground("ChatRoomApiUtil_queryFansGroupHangOutStatus", new ACallableS2S1001000_34(secUid, 1)).continueWith(new AContinuationS679S0100000_34(aLambdaS507S0200000_34, 27), Task.UI_THREAD_EXECUTOR);
        }
    }
}
