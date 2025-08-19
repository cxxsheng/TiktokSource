package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet;

import X.C0MXR;
import X.C1704980uMP;
import X.C1745790vQE;
import X.C1745830vQI;
import Y.AObjectS171S0100000_34;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.im.core.proto.ImDynamicPatch;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.bullet.IMBulletService;
import com.ss.android.ugc.aweme.im.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.im.bullet.bean.ClientData;
import com.ss.android.ugc.aweme.im.bullet.bean.EnumTypeAdapterFactory;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NameCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class BulletCardCellLogic extends AbsCellLogic<BulletCardState, BulletCardCellUI> implements IBulletLifeCycle {
    public String bulletBundle;
    public String bulletChannel;
    public final Lazy bulletContent$delegate;
    public C1745790vQE bulletMsgDelegate;
    public final IBulletService bulletService;
    public final Observer<ChatRoomState> chatRoomStateObserver;
    public ILynxClientDelegate lynxClient;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final ChatRoomStateServiceLogic roomStateServiceLogic;
    public final C0MXR<? extends BaseContent> splitData;

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public void onBulletViewRelease() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public void onClose() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public ILynxClientDelegate getLynxClient() {
        return this.lynxClient;
    }

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.splitData;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public void onOpen() {
        IMLog.i("onOpen");
    }

    public final ImBulletViewContent getBulletContent() {
        return (ImBulletViewContent) this.bulletContent$delegate.getValue();
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public void onBulletViewCreate() {
        IMBulletService.LJIILIIL().LJIIL("onBulletViewCreate");
    }

    public final void onChatRoomStateChange() {
        setState(new ALambdaS918S0100000_34(this, 584));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onCreate() {
        super.onCreate();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = this.roomStateServiceLogic;
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(this.chatRoomStateObserver);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onDestroy() {
        super.onDestroy();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = this.roomStateServiceLogic;
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIJJLI(this.chatRoomStateObserver);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int getCacheHeight() {
        /*
            r3 = this;
            com.bytedance.im.core.model.Message r1 = r3.getCurrentMessage()
            java.lang.String r0 = "a:height_px"
            java.lang.String r0 = r1.getLocalExtValue(r0)
            if (r0 == 0) goto L1a
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r0 == 0) goto L1a
            int r0 = r0.intValue()
        L16:
            if (r0 != 0) goto L19
            r0 = -1
        L19:
            return r0
        L1a:
            com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent r0 = r3.getBulletContent()
            if (r0 == 0) goto L45
            com.bytedance.im.core.proto.ImDynamicPatch r0 = r0.getImDynamicPatch()
            if (r0 == 0) goto L45
            java.lang.Integer r2 = r0.default_height
        L28:
            android.content.Context r1 = r3.getContext()
            boolean r0 = com.ss.android.ugc.aweme.im.zoom.IMViewZoomHelper.LIZJ()
            if (r0 == 0) goto L43
            X.0y3O r0 = X.C1846950y3O.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.zoom.IMLargeFontModeOpt.LIZ()
            if (r0 == 0) goto L43
            r0 = 1
        L3e:
            int r0 = X.C1746230vQw.LIZ(r1, r2, r0)
            goto L16
        L43:
            r0 = 0
            goto L3e
        L45:
            r2 = 0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic.getCacheHeight():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int getCacheWidth() {
        /*
            r3 = this;
            com.bytedance.im.core.model.Message r1 = r3.getCurrentMessage()
            java.lang.String r0 = "a:width_px"
            java.lang.String r0 = r1.getLocalExtValue(r0)
            if (r0 == 0) goto L1a
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r0 == 0) goto L1a
            int r0 = r0.intValue()
        L16:
            if (r0 != 0) goto L19
            r0 = -1
        L19:
            return r0
        L1a:
            com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent r0 = r3.getBulletContent()
            if (r0 == 0) goto L45
            com.bytedance.im.core.proto.ImDynamicPatch r0 = r0.getImDynamicPatch()
            if (r0 == 0) goto L45
            java.lang.Integer r2 = r0.default_width
        L28:
            android.content.Context r1 = r3.getContext()
            boolean r0 = com.ss.android.ugc.aweme.im.zoom.IMViewZoomHelper.LIZJ()
            if (r0 == 0) goto L43
            X.0y3O r0 = X.C1846950y3O.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.zoom.IMLargeFontModeOpt.LIZ()
            if (r0 == 0) goto L43
            r0 = 1
        L3e:
            int r0 = X.C1746230vQw.LIZ(r1, r2, r0)
            goto L16
        L43:
            r0 = 0
            goto L3e
        L45:
            r2 = 0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic.getCacheWidth():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003b A[PHI: r3
      0x003b: PHI (r3v12 com.bytedance.im.core.model.Conversation) = (r3v11 com.bytedance.im.core.model.Conversation), (r3v13 com.bytedance.im.core.model.Conversation) binds: [B:5:0x0016, B:9:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0128 A[Catch: all -> 0x013f, TRY_LEAVE, TryCatch #3 {, blocks: (B:63:0x0128, B:61:0x0124), top: B:93:0x0124 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0171 A[Catch: Exception -> 0x0177, TRY_LEAVE, TryCatch #1 {Exception -> 0x0177, blocks: (B:71:0x0167, B:73:0x016b, B:75:0x0171), top: B:89:0x0167 }] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void asyncUpdateState() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic.asyncUpdateState():void");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        this.lynxClient = iLynxClientDelegate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        String str = this.bulletChannel;
        if (str != null && str.length() > 0) {
            setState(new ALambdaS918S0100000_34(this, 585));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BulletCardCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.splitData = param.LIZIZ;
        this.bulletContent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 465));
        this.bulletService = IMBulletService.LJIILIIL();
        this.bulletChannel = "";
        this.bulletBundle = "";
        this.chatRoomStateObserver = new AObjectS171S0100000_34(this, 68);
        this.roomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        C1745830vQI.LIZ(uri);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadFail(Uri uri, Throwable th) {
        C1745830vQI.LIZJ(uri, th);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        C1745830vQI.LJ(uri);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onFallback(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        IMLog.i("onRuntimeReady");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0046 A[PHI: r4
      0x0046: PHI (r4v3 java.lang.String) = (r4v1 java.lang.String), (r4v4 java.lang.String) binds: [B:24:0x0044, B:22:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void getBulletChannelBundle(android.net.Uri r10, X.C1745870vQM r11) {
        /*
            r9 = this;
            java.lang.String r5 = ""
            if (r10 == 0) goto Lc
            java.lang.String r0 = "channel"
            java.lang.String r0 = r10.getQueryParameter(r0)     // Catch: java.lang.Exception -> L1d
            if (r0 != 0) goto Ld
        Lc:
            r0 = r5
        Ld:
            r9.bulletChannel = r0     // Catch: java.lang.Exception -> L1d
            if (r10 == 0) goto L19
            java.lang.String r0 = "bundle"
            java.lang.String r0 = r10.getQueryParameter(r0)     // Catch: java.lang.Exception -> L1d
            if (r0 != 0) goto L1a
        L19:
            r0 = r5
        L1a:
            r9.bulletBundle = r0     // Catch: java.lang.Exception -> L1d
            goto L79
        L1d:
            r2 = move-exception
            java.lang.String r4 = "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.bul.BulletCardCellLogic"
            java.lang.String r3 = "gbulcha2bun"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r3, r1, r0)
            r9.bulletChannel = r5
            r9.bulletBundle = r5
            com.ss.android.ugc.aweme.im.bullet.api.IBulletService r3 = r9.bulletService
            if (r3 == 0) goto L72
            if (r11 == 0) goto L43
            com.ss.android.ugc.aweme.im.bullet.bean.ClientData r0 = r11.LIZIZ
            if (r0 == 0) goto L43
            com.ss.android.ugc.aweme.im.bullet.bean.MessageInfo r0 = r0.getMessageInfo()
            if (r0 == 0) goto L43
            java.lang.String r4 = r0.getMessageId()
            if (r4 != 0) goto L46
        L43:
            r4 = r5
            if (r11 == 0) goto L4f
        L46:
            com.bytedance.im.core.proto.ImDynamicPatch r0 = r11.LIZ
            if (r0 == 0) goto L4f
            java.lang.String r0 = r0.card_type
            if (r0 == 0) goto L4f
            r5 = r0
        L4f:
            java.lang.String r6 = "bindCommon"
            java.lang.String r7 = "getBulletChannelBundle"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getBulletChannelBundle 异常！,uri:"
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = ",e:"
            r1.append(r0)
            java.lang.String r0 = r2.getMessage()
            r1.append(r0)
            java.lang.String r8 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.LJI(r4, r5, r6, r7, r8)
        L72:
            r1 = 14
            r0 = 0
            X.C559630LqQ.LJI(r2, r0, r0, r1)
            return
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic.getBulletChannelBundle(android.net.Uri, X.0vQM):void");
    }

    public final int hideAvatarIfNeed(boolean z, boolean z2) {
        if (z) {
            if (z2) {
                AvatarCellLogic avatarCellLogic = (AvatarCellLogic) getCellInteract().LJIJI(AvatarCellLogic.class);
                if (avatarCellLogic != null) {
                    avatarCellLogic.hideAvatar();
                }
                TimeCellLogic timeCellLogic = (TimeCellLogic) getCellInteract().LJIJI(TimeCellLogic.class);
                if (timeCellLogic != null) {
                    timeCellLogic.hideTime();
                }
                NameCellLogic nameCellLogic = (NameCellLogic) getCellInteract().LJIJI(NameCellLogic.class);
                if (nameCellLogic != null) {
                    nameCellLogic.hideName();
                }
            }
            return (int) (UIUtils.getScreenWidth(getContext()) - UIUtils.dip2Px(getContext(), 24.0f));
        }
        return 0;
    }

    private final HunterDynamicData preInitHunterDynamicData(ImDynamicPatch imDynamicPatch, ClientData clientData) throws JSONException {
        String str;
        JSONObject jSONObjectAnyToJSONObject;
        String str2;
        if (imDynamicPatch == null || (str = imDynamicPatch.raw_data) == null) {
            str = "{}";
        }
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(new EnumTypeAdapterFactory());
        Gson gsonCreate = gsonBuilder.create();
        try {
            jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(gsonCreate, clientData);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.bul.BulletCardCellLogic", "preInitHunterDynamicData", "org/json/JSONException", ProfileManager.VERSION);
            String json = GsonProtectorUtils.toJson(gsonCreate, clientData);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hunter_lynx_error: JSONExceptionmessage: ");
            sb.append(e.getMessage());
            sb.append("mClientData = ");
            sb.append(clientData);
            sb.append("; clientDataString = ");
            sb.append(json);
            sb.append("; raw_data = ");
            jSONObjectAnyToJSONObject = null;
            if (imDynamicPatch != null) {
                str2 = imDynamicPatch.raw_data;
            } else {
                str2 = null;
            }
            sb.append(str2);
            IMLog.i(StringBuilderCache.release(sb));
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt(PushMessageHelper.ERROR_MESSAGE, e.getMessage());
            jSONObject.putOpt("client_data", clientData);
            jSONObject.putOpt("client_data_string", json);
            ApmAgent.monitorEvent("hunter_lynx_error", null, jSONObject, null);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("lynx_preset_height_spec", 0);
        bundle.putInt("lynx_preset_width", 0);
        return new HunterDynamicData(str, jSONObjectAnyToJSONObject, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("imDynamicPatch", imDynamicPatch), TuplesKt.to("clientData", clientData)), null, bundle, null, null, 980);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        C1745830vQI.LIZIZ(uri);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        C1745830vQI.LIZLLL(uri, schemaModelUnion);
    }
}
