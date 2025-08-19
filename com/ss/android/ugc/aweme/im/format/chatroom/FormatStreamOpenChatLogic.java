package com.ss.android.ugc.aweme.im.format.chatroom;

import X.InterfaceC1708010uRI;
import X.InterfaceC1728110uxi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.AIChatLoadingService;
import com.ss.android.ugc.aweme.im.format.chatroom.formatengine.FormatEngineServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatSendQueryLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatTechLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class FormatStreamOpenChatLogic extends RipsServiceLogic implements InterfaceC1708010uRI {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f10591m;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final ReadOnlyProperty f;
    public final ReadOnlyProperty g;
    public final ReadOnlyProperty h;
    public final ReadOnlyProperty i;
    public final CompositeDisposable j;
    public final SessionInfo k;
    public boolean l;

    @Override // X.InterfaceC1708010uRI
    public final void LIZ() {
    }

    public final FormatPlayServiceLogic LJIILLIIL() {
        return (FormatPlayServiceLogic) this.f.getValue(this, f10591m[3]);
    }

    public final ListLogicApi LJIIZILJ() {
        return (ListLogicApi) this.h.getValue(this, f10591m[5]);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ((FormatEngineServiceLogic) this.c.getValue(this, f10591m[0])).LJIILLIIL(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        FormatEngineServiceLogic formatEngineServiceLogic = (FormatEngineServiceLogic) this.c.getValue(this, f10591m[0]);
        formatEngineServiceLogic.getClass();
        formatEngineServiceLogic.d.remove(this);
        this.j.clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatStreamOpenChatLogic.class, "formatEngineServiceLogic", "getFormatEngineServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/formatengine/FormatEngineServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatStreamOpenChatLogic.class, "techLoggerService", "getTechLoggerService()Lcom/ss/android/ugc/aweme/im/format/log/FormatTechLoggerServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatStreamOpenChatLogic.class, "loggerService", "getLoggerService()Lcom/ss/android/ugc/aweme/im/format/log/FormatLoggerServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FormatStreamOpenChatLogic.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(FormatStreamOpenChatLogic.class, "aiChatLoadingService", "getAiChatLoadingService()Lcom/ss/android/ugc/aweme/im/business/chat/msgcell/vh/ai/loading/AIChatLoadingService;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(FormatStreamOpenChatLogic.class, "listLogic", "getListLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(FormatStreamOpenChatLogic.class, "sendQueryLogic", "getSendQueryLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/single/logic/FormatSendQueryLogic;", 0);
        Reflection.property1(propertyReference1Impl7);
        f10591m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004c A[PHI: r5
      0x004c: PHI (r5v1 long) = (r5v0 long), (r5v3 long), (r5v3 long) binds: [B:49:0x00b4, B:20:0x0042, B:22:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ() {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.format.chatroom.FormatStreamOpenChatLogic.LJIJ():void");
    }

    @Override // X.InterfaceC1708010uRI
    public final void LJII(FormatRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        if (!this.l && (!LJIIZILJ().getAdapterList().isEmpty())) {
            LJIJ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatStreamOpenChatLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, FormatEngineServiceLogic.class, null);
        this.d = getInjectionAware().LJIIIZ(this, FormatTechLoggerServiceLogic.class, null);
        this.e = getInjectionAware().LJIIIZ(this, FormatLoggerServiceLogic.class, null);
        this.f = getInjectionAware().LJIIIZ(this, FormatPlayServiceLogic.class, null);
        this.g = getInjectionAware().LJI(this, AIChatLoadingService.class, null);
        this.h = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.i = getInjectionAware().LJIIIZ(this, FormatSendQueryLogic.class, null);
        this.j = new CompositeDisposable();
        this.k = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
