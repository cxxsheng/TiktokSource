package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C16ET;
import X.C1723910uqw;
import X.C1849460y7R;
import X.InterfaceC1728110uxi;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.im.abtest.IMOpenSchemaEnterChatSafeSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class SchemaActionServiceLogic extends RipsServiceLogic {
    public final SessionInfo c;
    public C1723910uqw d;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onPause() {
        super.onPause();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onResume() {
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        C1723910uqw c1723910uqw = this.d;
        if (c1723910uqw != null) {
            IMLog2.LJIIJ(IMModuleTag.MANGO_CONTACT, "ImSchemaActionManager clear", null);
            c1723910uqw.LIZIZ = null;
        }
        this.d = null;
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        String openSchema;
        String openSchema2;
        String str;
        String str2;
        String str3;
        String strReplace$default;
        super.onCreate();
        if (this.c.getActionType() == 4 && (openSchema = this.c.getOpenSchema()) != null && openSchema.length() != 0) {
            if (this.d == null) {
                this.d = new C1723910uqw(this.c);
            }
            C1723910uqw c1723910uqw = this.d;
            if (c1723910uqw != null && (openSchema2 = this.c.getOpenSchema()) != null && openSchema2.length() != 0) {
                IMModuleTag iMModuleTag = IMModuleTag.MANGO_CONTACT;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("processOpenSchema, schema = ");
                sb.append(openSchema2);
                String strReplace$default2 = null;
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                c1723910uqw.LIZIZ = openSchema2;
                if (openSchema2 == null || !StringsKt__StringsKt.contains$default((CharSequence) openSchema2, (CharSequence) "://", false, 2, (Object) null)) {
                    c1723910uqw.LIZIZ = URLDecoder.decode(c1723910uqw.LIZIZ);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("realOpenSchema, schema = ");
                sb2.append(c1723910uqw.LIZIZ);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity != null && (str = c1723910uqw.LIZIZ) != null) {
                    if (str.length() != 0) {
                        String conversationId = c1723910uqw.LIZ.getConversationId();
                        if (!TextUtils.isEmpty(conversationId) && (str3 = c1723910uqw.LIZIZ) != null && StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) "CONVERSATION_ID", false, 2, (Object) null)) {
                            String str4 = c1723910uqw.LIZIZ;
                            if (str4 != null) {
                                strReplace$default = StringsKt__StringsJVMKt.replace$default(str4, "CONVERSATION_ID", conversationId, false, 4, (Object) null);
                            } else {
                                strReplace$default = null;
                            }
                            c1723910uqw.LIZIZ = strReplace$default;
                        }
                        String singleChatFromSecUserId = c1723910uqw.LIZ.getSingleChatFromSecUserId();
                        if (!TextUtils.isEmpty(singleChatFromSecUserId) && (str2 = c1723910uqw.LIZIZ) != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "OTHER_SEC_ID", false, 2, (Object) null)) {
                            String str5 = c1723910uqw.LIZIZ;
                            if (str5 != null) {
                                if (singleChatFromSecUserId == null) {
                                    singleChatFromSecUserId = "";
                                }
                                strReplace$default2 = StringsKt__StringsJVMKt.replace$default(str5, "OTHER_SEC_ID", singleChatFromSecUserId, false, 4, (Object) null);
                            }
                            c1723910uqw.LIZIZ = strReplace$default2;
                        }
                        strReplace$default2 = c1723910uqw.LIZIZ;
                    }
                    if (((Boolean) IMOpenSchemaEnterChatSafeSetting.LIZ.getValue()).booleanValue()) {
                        if (strReplace$default2 != null && IMExtensionsKt.isNonNullOrEmpty(strReplace$default2)) {
                            C16ET c16etLIZ = C1849460y7R.LIZ(strReplace$default2);
                            c16etLIZ.LJFF = "smart_router";
                            c16etLIZ.LIZ = new WeakReference<>(topActivity);
                            c16etLIZ.LIZIZ();
                            return;
                        }
                        return;
                    }
                    SmartRouter.buildRoute(topActivity, strReplace$default2).open();
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SchemaActionServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
