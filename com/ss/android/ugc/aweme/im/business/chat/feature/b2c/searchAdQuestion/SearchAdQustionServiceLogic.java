package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.searchAdQuestion;

import X.C03MZ;
import X.C1866710yZG;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftServiceManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.sendmsg.SendMsgServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.SearchAdQuestion;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SearchAdQustionServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final SessionInfo c;
    public final DraftServiceManager d;
    public final ReadOnlyProperty e;
    public boolean f;
    public boolean g;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SearchAdQustionServiceLogic.class, "sendMsgServiceLogic", "getSendMsgServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/sendmsg/SendMsgServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        h = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        Map<String, String> mapEmptyMap;
        MutableLiveData mutableLiveData;
        MutableLiveData<Pair<Long, String>> mutableLiveData2;
        super.onCreate();
        IMModuleTag iMModuleTag = IMModuleTag.SearchAdQuestion;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mSessionInfo.searchAdQuestion:");
        sb.append(this.c.getSearchAdQuestion());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        SendMsgServiceLogic sendMsgServiceLogic = (SendMsgServiceLogic) this.e.getValue(this, h[0]);
        if (sendMsgServiceLogic != null && (mutableLiveData2 = sendMsgServiceLogic.o) != null) {
            mutableLiveData2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C03MZ(new ALambdaS918S0100000_34(this, 140)));
        }
        DraftServiceManager draftServiceManager = this.d;
        if (draftServiceManager != null && (mutableLiveData = draftServiceManager.h) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C03MZ(new ALambdaS918S0100000_34(this, 141)));
            return;
        }
        IMLog2.LJIIJ(iMModuleTag, "draftApi?.initDraftEvent:null", null);
        if (this.c.getSearchAdQuestion() == null) {
            return;
        }
        SearchAdQuestion searchAdQuestion = this.c.getSearchAdQuestion();
        if (searchAdQuestion == null || (mapEmptyMap = searchAdQuestion.getEnterChatParams()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        C1866710yZG.LJFF("preset_content_show", MapsKt__MapsKt.plus(mapEmptyMap, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_chat_id", this.c.getConversationId()))));
        this.g = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAdQustionServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = (DraftServiceManager) getInjectionAware().LIZ(DraftServiceManager.class, null);
        this.e = getInjectionAware().LJI(this, SendMsgServiceLogic.class, null);
    }
}
