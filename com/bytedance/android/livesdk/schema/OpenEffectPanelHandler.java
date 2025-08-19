package com.bytedance.android.livesdk.schema;

import X.C1425300n5J;
import X.C1425320n5L;
import X.C1431860nFt;
import X.C1434660nKP;
import X.C1435400nLb;
import X.C944660aa5;
import X.InterfaceC1432230nGU;
import android.net.Uri;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.livesdk.chatroom.event.OpenStickerEventKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.OpenEffectPanelHandler;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdkapi.depend.model.InsertEffectType;
import com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes25.dex */
public final class OpenEffectPanelHandler implements IBaseSchemaHandler<C1425300n5J> {
    public static final C1425320n5L Companion = new Object() { // from class: X.0n5L
    };
    public final Lazy stickerDataManager$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(460));

    private final InterfaceC1432230nGU getStickerDataManager() {
        return (InterfaceC1432230nGU) this.stickerDataManager$delegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_open_live_effect_panel");
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
    
        if (r1 != com.bytedance.android.livesdkapi.depend.model.live.LiveMode.VIDEO) goto L6;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004f A[PHI: r2
      0x004f: PHI (r2v6 java.lang.String) = (r2v1 java.lang.String), (r2v7 java.lang.String) binds: [B:23:0x004d, B:21:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0055 A[PHI: r2
      0x0055: PHI (r2v5 java.lang.String) = (r2v1 java.lang.String), (r2v6 java.lang.String) binds: [B:23:0x004d, B:25:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0058 A[PHI: r2 r11
      0x0058: PHI (r2v2 java.lang.String) = (r2v5 java.lang.String), (r2v6 java.lang.String) binds: [B:27:0x0056, B:25:0x0053] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r11v0 java.lang.String) = (r11v2 java.lang.String), (r11v3 java.lang.String) binds: [B:27:0x0056, B:25:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handle(android.content.Context r20, X.C1425300n5J r21) throws org.json.JSONException {
        /*
            r19 = this;
            X.04YG r6 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r1 = 0
            r2 = 0
            r5 = 3
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r6, r1, r2, r5)
            r12 = 0
            r18 = 1
            if (r0 != 0) goto L27
            X.0WAJ r4 = X.C1566205xx.LIZ
            java.lang.Class<com.bytedance.android.live.broadcast.api.IBroadcastService> r0 = com.bytedance.android.live.broadcast.api.IBroadcastService.class
            java.lang.Object r0 = r4.LIZIZ(r0)
            com.bytedance.android.live.broadcast.api.IBroadcastService r0 = (com.bytedance.android.live.broadcast.api.IBroadcastService) r0
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r4 = r0.getPreviewLiveMode()
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.VIDEO
            if (r4 == r0) goto L27
        L21:
            java.lang.String r0 = "请在视频开播时使用特效"
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            return r18
        L27:
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r6, r1, r2, r5)
            if (r0 == 0) goto L42
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r6, r1, r2, r5)
            if (r0 == 0) goto L3d
            X.06eo r0 = r0.Yl1()
            if (r0 == 0) goto L3d
            java.lang.Object r1 = r0.getValue()
        L3d:
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.VIDEO
            if (r1 == r0) goto L42
            goto L21
        L42:
            java.lang.String r9 = ""
            if (r21 == 0) goto L4c
            java.lang.String r2 = r21.LIZ()
            if (r2 != 0) goto L4f
        L4c:
            r2 = r9
            if (r21 == 0) goto L55
        L4f:
            java.lang.String r11 = r21.LJ()
            if (r11 != 0) goto L58
        L55:
            r11 = r9
            if (r21 == 0) goto L72
        L58:
            java.lang.String r0 = r21.LIZIZ()
            if (r0 == 0) goto L5f
            r9 = r0
        L5f:
            java.lang.Boolean r0 = r21.LIZJ()
            if (r0 == 0) goto L68
            r0.booleanValue()
        L68:
            java.lang.Boolean r0 = r21.LIZLLL()
            if (r0 == 0) goto L72
            boolean r12 = r0.booleanValue()
        L72:
            java.lang.String r0 = "campaign"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            r8 = r19
            if (r0 == 0) goto La6
            X.0nGU r0 = r8.getStickerDataManager()
            java.lang.String r1 = X.C1431860nFt.LIZJ
            boolean r0 = r0.LIZJ(r1)
            if (r0 != 0) goto L9b
            X.0nGU r0 = r8.getStickerDataManager()
            X.0n5K r7 = new X.0n5K
            r10 = r2
            r7.<init>(r8)
            r3 = 0
            java.lang.String r5 = "0"
            r6 = 0
            r4 = r3
            r0.LJIILL(r1, r2, r3, r4, r5, r6, r7)
            return r18
        L9b:
            r13 = r9
            r14 = r2
            r15 = r11
            r16 = r8
            r17 = r12
            handle$openStickerDialog(r13, r14, r15, r16, r17, r18)
            return r18
        La6:
            r5 = 0
            r0 = r9
            r1 = r2
            r2 = r11
            r3 = r8
            r4 = r12
            handle$openStickerDialog(r0, r1, r2, r3, r4, r5)
            return r18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.schema.OpenEffectPanelHandler.handle(android.content.Context, X.0n5J):boolean");
    }

    public final void realOpen(Effect effect, String effectID, boolean z, String tabKey, String subCategoryTabKey) throws JSONException {
        InsertStickerInfo insertStickerInfo;
        int i;
        String str;
        Intrinsics.checkNotNullParameter(effectID, "effectID");
        Intrinsics.checkNotNullParameter(tabKey, "tabKey");
        Intrinsics.checkNotNullParameter(subCategoryTabKey, "subCategoryTabKey");
        if (z && effect != null) {
            InsertEffectType insertEffectType = InsertEffectType.Other;
            Sticker stickerLIZIZ = C1434660nKP.LIZIZ(effect);
            Effect effect2 = new Effect(effect);
            i = 0;
            Boolean value = LiveEffectSettings.LIVE_STICKER_DIALOG_SCHEMA_ENABLE_FORCE_INSERT.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            insertStickerInfo = new InsertStickerInfo(insertEffectType, stickerLIZIZ, effect2, tabKey, false, true, true, subCategoryTabKey, value.booleanValue());
        } else {
            i = 0;
            insertStickerInfo = new InsertStickerInfo(InsertEffectType.Other, (Sticker) null, (Effect) null, tabKey, false, true, false, subCategoryTabKey, 320);
        }
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_OPEN_STICKER_DIALOG_SCHEMA, null, null, null);
        c944660aa5LIZJ.LJIILIIL(i);
        c944660aa5LIZJ.LIZJ(tabKey);
        if (effect != null) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c944660aa5LIZJ.LIZLLL(str);
        c944660aa5LIZJ.LJIIIIZZ(effectID, "effectID");
        c944660aa5LIZJ.LIZ().LIZ();
        RxBus.LIZJ().LIZ(new OpenStickerEventKt(insertStickerInfo));
    }

    public static final void handle$openStickerDialog(final String str, final String str2, final String str3, final OpenEffectPanelHandler openEffectPanelHandler, final boolean z, boolean z2) throws JSONException {
        InsertEffectType insertEffectType;
        Object next;
        if (z2) {
            insertEffectType = InsertEffectType.Campaign;
        } else {
            insertEffectType = InsertEffectType.Other;
        }
        if (str.length() == 0) {
            RxBus.LIZJ().LIZ(new OpenStickerEventKt(new InsertStickerInfo(insertEffectType, (Sticker) null, (Effect) null, str2, false, true, false, str3, 320)));
            return;
        }
        Effect effect = null;
        if (z2) {
            List<String> list = LiveEffectContext.LJII;
            Iterator<T> it = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJIIJ().LIZLLL(C1431860nFt.LIZJ).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((Effect) next).getEffect_id(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Effect effect2 = (Effect) next;
            if (effect2 != null) {
                effect = new Effect(effect2);
            }
            openEffectPanelHandler.realOpen(effect, str, z, str2, str3);
            return;
        }
        List<String> list2 = LiveEffectContext.LJII;
        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZLLL().fetchEffectList2(CollectionsKt__CollectionsKt.mutableListOf(str), null, new IFetchEffectListByIdsListener() { // from class: X.0n5I
            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectListResponse effectListResponse) throws JSONException {
                Effect effect3;
                List<Effect> effect_list;
                Effect effect4;
                EffectListResponse effectListResponse2 = effectListResponse;
                OpenEffectPanelHandler openEffectPanelHandler2 = this.LIZ;
                if (effectListResponse2 != null && (effect_list = effectListResponse2.getEffect_list()) != null && (effect4 = (Effect) CollectionsKt___CollectionsKt.firstOrNull((List) effect_list)) != null) {
                    effect3 = new Effect(effect4);
                } else {
                    effect3 = null;
                }
                openEffectPanelHandler2.realOpen(effect3, str, z, str2, str3);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
            public final void onFail(ExceptionResult exceptionResult) {
                String msg;
                if (LiveEffectSettings.LIVE_STICKER_DIALOG_SCHEMA_ENABLE_FORCE_INSERT.getValue().booleanValue()) {
                    String tab = str2;
                    String id = str;
                    if (exceptionResult == null || (msg = exceptionResult.getMsg()) == null) {
                        msg = "";
                    }
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    Intrinsics.checkNotNullParameter(id, "id");
                    C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_FETCH_STICKER_FAIL, null, null, null);
                    c944660aa5LIZJ.LJIILIIL(-1);
                    c944660aa5LIZJ.LJIIIIZZ(tab, "tab");
                    c944660aa5LIZJ.LJIIIIZZ(id, "effect_id");
                    c944660aa5LIZJ.LJIIIIZZ(msg, "err_msg");
                    c944660aa5LIZJ.LIZ().LIZ();
                }
            }
        });
    }
}
