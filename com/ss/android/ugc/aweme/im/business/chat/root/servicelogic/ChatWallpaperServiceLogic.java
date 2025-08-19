package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C0K11;
import X.C1710510uVK;
import X.C558270LoE;
import X.InterfaceC1728110uxi;
import X.InterfaceC572520MQt;
import Y.AObjectS151S0100000_13;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.abtest.ImChatBgNotifyBugfixSetting;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public final class ChatWallpaperServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] i;
    public ChatWallpaperHelper c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final SessionInfo f;
    public final List<InterfaceC572520MQt> g;
    public final ReadOnlyProperty h;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onResume() {
        super.onResume();
        ChatWallpaperHelper chatWallpaperHelper = this.c;
        if (chatWallpaperHelper != null) {
            ChatWallpaperHelper.LJIILJJIL.put(chatWallpaperHelper.LIZIZ, new WeakReference<>(chatWallpaperHelper));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChatWallpaperServiceLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChatWallpaperServiceLogic.class, "rootConversationInfoServiceLogic", "getRootConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/RootConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ChatWallpaperServiceLogic.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        ChatWallpaperHelper chatWallpaperHelper = this.c;
        if (chatWallpaperHelper != null) {
            ((CompositeDisposable) chatWallpaperHelper.LJIILIIL.getValue()).dispose();
            ChatWallpaperHelper.LJIILJJIL.remove(chatWallpaperHelper.LIZIZ);
        }
        ((ArrayList) this.g).clear();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        MutableLiveData<C1710510uVK> mutableLiveData;
        super.onCreate();
        AObjectS151S0100000_13 aObjectS151S0100000_13 = new AObjectS151S0100000_13(this, 75);
        if (this.f.isThreadChat()) {
            RootConversationInfoServiceLogic rootConversationInfoServiceLogic = (RootConversationInfoServiceLogic) this.e.getValue(this, i[1]);
            if (rootConversationInfoServiceLogic != null && (mutableLiveData = rootConversationInfoServiceLogic.e) != null) {
                mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), aObjectS151S0100000_13);
            }
        } else {
            ((ConversationInfoServiceLogic) this.d.getValue(this, i[0])).h.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), aObjectS151S0100000_13);
        }
        if (ImChatBgNotifyBugfixSetting.LIZ()) {
            LiveData<C558270LoE> chatBgChange = ((ChatRoomRootUIApi) this.h.getValue(this, i[2])).getChatBgChange();
            if (chatBgChange != null) {
                chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K11(new ALambdaS897S0100000_13(this, 411)));
                return;
            }
            return;
        }
        ChatWallpaperHelper chatWallpaperHelper = this.c;
        if (chatWallpaperHelper == null) {
            return;
        }
        chatWallpaperHelper.LJI((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new ALambdaS897S0100000_13(this, 412));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatWallpaperServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.d = getInjectionAware().LJIIIZ(this, ConversationInfoServiceLogic.class, null);
        this.e = getInjectionAware().LJI(this, RootConversationInfoServiceLogic.class, null);
        this.f = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.g = new ArrayList();
        this.h = getInjectionAware().LJIIIZ(this, ChatRoomRootUIApi.class, null);
    }
}
