package com.ss.android.ugc.aweme.im.business.chat.foundation.enterchat.callupschema;

import X.C557940Lnh;
import X.InterfaceC1728110uxi;
import X.RunnableC1724040ur9;
import android.net.Uri;
import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.net.URLDecoder;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class GroupTaskCallUpServiceLogic extends RipsServiceLogic {
    public final SessionInfo c;
    public ImGroupTaskCallupManager d;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onPause() {
        super.onPause();
        ImGroupTaskCallupManager imGroupTaskCallupManager = this.d;
        if (imGroupTaskCallupManager != null) {
            imGroupTaskCallupManager.LJI = Boolean.FALSE;
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onResume() {
        super.onResume();
        ImGroupTaskCallupManager imGroupTaskCallupManager = this.d;
        if (imGroupTaskCallupManager != null) {
            imGroupTaskCallupManager.LJI = Boolean.TRUE;
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        ImGroupTaskCallupManager imGroupTaskCallupManager = this.d;
        if (imGroupTaskCallupManager != null) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_PANEL_ROUTE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GroupTaskCallUp, clear, this = ");
            sb.append(imGroupTaskCallupManager);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            QmiHandler.removeCallbacks2((Handler) imGroupTaskCallupManager.LJIIL.getValue(), imGroupTaskCallupManager.LJIIJ);
            QmiHandler.removeCallbacks2((Handler) imGroupTaskCallupManager.LJIIL.getValue(), imGroupTaskCallupManager.LJIIJJI);
            imGroupTaskCallupManager.LJII = null;
            imGroupTaskCallupManager.LIZIZ = null;
        }
        this.d = null;
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        String openSchema;
        String openSchema2;
        Long lLIZ;
        C557940Lnh c557940Lnh;
        String string;
        super.onCreate();
        if (this.c.getActionType() == 2 && (openSchema = this.c.getOpenSchema()) != null && openSchema.length() != 0) {
            String strValueOf = null;
            if (this.d == null) {
                Map<String, String> logExtras = this.c.getLogExtras();
                if (logExtras != null) {
                    string = FormatExtensionKtKt.getString(logExtras, "task_schema_ext");
                } else {
                    string = null;
                }
                this.d = new ImGroupTaskCallupManager(this.c.getConversationId(), this.c.getTaskType(), this.c.getSchemaJumpConfig(), this.c.getEnterFromForMob(), this.c.getEnterMethodForMob(), string);
            }
            ImGroupTaskCallupManager imGroupTaskCallupManager = this.d;
            if (imGroupTaskCallupManager != null && (openSchema2 = this.c.getOpenSchema()) != null && openSchema2.length() != 0) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_PANEL_ROUTE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GroupTaskCallUp, processOpenSchema, schema = ");
                sb.append(openSchema2);
                sb.append(", schemaJumpConfig= ");
                sb.append(imGroupTaskCallupManager.LIZJ);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                imGroupTaskCallupManager.LJII = openSchema2;
                long jLongValue = 500;
                if (imGroupTaskCallupManager.LJIIIZ == null) {
                    String str = imGroupTaskCallupManager.LIZJ;
                    if (str != null) {
                        try {
                            c557940Lnh = (C557940Lnh) GsonUtil.fromJson(str, C557940Lnh.class);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fou.ent50.callupschema.img6", "propsc", "java/lang/Throwable", ProfileManager.VERSION);
                            c557940Lnh = new C557940Lnh(500L, null);
                        }
                    } else {
                        c557940Lnh = new C557940Lnh(500L, null);
                    }
                    imGroupTaskCallupManager.LJIIIZ = c557940Lnh;
                }
                String str2 = imGroupTaskCallupManager.LJII;
                if (str2 == null || !StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "://", false, 2, (Object) null)) {
                    imGroupTaskCallupManager.LJII = URLDecoder.decode(imGroupTaskCallupManager.LJII);
                }
                Uri uri = Uri.parse(imGroupTaskCallupManager.LJII);
                if (imGroupTaskCallupManager.LIZIZ == null) {
                    try {
                        strValueOf = String.valueOf(uri.getQueryParameter("task_type"));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fou.ent50.callupschema.img6", "propsc", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    imGroupTaskCallupManager.LIZIZ = strValueOf;
                }
                Handler handler = (Handler) imGroupTaskCallupManager.LJIIL.getValue();
                RunnableC1724040ur9 runnableC1724040ur9 = imGroupTaskCallupManager.LJIIJJI;
                C557940Lnh c557940Lnh2 = imGroupTaskCallupManager.LJIIIZ;
                if (c557940Lnh2 != null && (lLIZ = c557940Lnh2.LIZ()) != null) {
                    jLongValue = lLIZ.longValue();
                }
                handler.postDelayed(runnableC1724040ur9, jLongValue);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupTaskCallUpServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
