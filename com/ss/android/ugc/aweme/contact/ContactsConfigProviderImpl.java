package com.ss.android.ugc.aweme.contact;

import X.InterfaceC194853115c;
import X.InterfaceC194854115d;
import X.InterfaceC194856115f;
import android.app.Application;
import android.content.Context;
import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.contactsKit.IContactsConfigProvider;
import com.bytedance.contactsKit.service.param.ContactsInitParams;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes33.dex */
public final class ContactsConfigProviderImpl implements IContactsConfigProvider {
    public static volatile ContactsConfigProviderImpl LIZ;

    public static ContactsConfigProviderImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ContactsConfigProviderImpl.class) {
                if (LIZ == null) {
                    LIZ = new ContactsConfigProviderImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.contactsKit.IContactsConfigProvider
    public final ContactsInitParams LIZ() {
        ContactsInitParams.Builder builder = new ContactsInitParams.Builder();
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        builder.LIZ = (Application) applicationContext;
        builder.LIZIZ = new InterfaceC194853115c() { // from class: X.115h
            @Override // X.InterfaceC194853115c
            public final String LIZ() {
                return AccountProxyService.userService().getCurUserId();
            }

            @Override // X.InterfaceC194853115c
            public final boolean isLogin() {
                return AccountProxyService.userService().isLogin();
            }
        };
        builder.LIZJ = Boolean.FALSE;
        builder.LIZLLL = new InterfaceC194856115f() { // from class: X.115i
            @Override // X.InterfaceC194856115f
            public final void logD(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                RelationLog.i("ContactsConfigProviderImpl", msg);
            }

            @Override // X.InterfaceC194856115f
            public final void logE(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                RelationLog.LIZ("ContactsConfigProviderImpl", msg);
            }
        };
        builder.LJ = new InterfaceC194854115d() { // from class: X.0fqI
            @Override // X.InterfaceC194854115d
            public final String LIZ(String encrypted) {
                Intrinsics.checkNotNullParameter(encrypted, "encrypted");
                try {
                    Map<String, Cipher> map = C1146900fqH.LIZIZ;
                    Cipher cipherLIZ = (Cipher) ((LinkedHashMap) map).get("xp+AWAoxb0d1neF+Xp3fr/QtbotKDC93");
                    if (cipherLIZ == null) {
                        cipherLIZ = C1146900fqH.LIZ(false);
                        if (cipherLIZ != null) {
                            map.put("xp+AWAoxb0d1neF+Xp3fr/QtbotKDC93", cipherLIZ);
                        } else {
                            return encrypted;
                        }
                    }
                    byte[] bArrDoFinal = cipherLIZ.doFinal(Base64.decode(encrypted, 0));
                    Intrinsics.checkNotNull(bArrDoFinal);
                    return new String(bArrDoFinal, Charsets.UTF_8);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.enc3", "dec1", "java/lang/Throwable", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere();
                    return encrypted;
                }
            }

            @Override // X.InterfaceC194854115d
            public final String LIZIZ(String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                try {
                    Map<String, Cipher> map = C1146900fqH.LIZ;
                    Cipher cipherLIZ = (Cipher) ((LinkedHashMap) map).get("xp+AWAoxb0d1neF+Xp3fr/QtbotKDC93");
                    if (cipherLIZ == null) {
                        cipherLIZ = C1146900fqH.LIZ(true);
                        if (cipherLIZ != null) {
                            map.put("xp+AWAoxb0d1neF+Xp3fr/QtbotKDC93", cipherLIZ);
                        } else {
                            return content;
                        }
                    }
                    byte[] bytes = content.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    byte[] bArrDoFinal = cipherLIZ.doFinal(bytes);
                    Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
                    String strEncodeToString = Base64.encodeToString(bArrDoFinal, 0);
                    Intrinsics.checkNotNull(strEncodeToString);
                    return strEncodeToString;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.enc3", "enc1", "java/lang/Throwable", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere();
                    return content;
                }
            }
        };
        builder.LJFF = AFLambdaS396S0000000_38.get$arr$(148);
        builder.LJI = AFLambdaS336S0000000_38.get$arr$(154);
        builder.LJII = (ContactsConfigProviderImpl$getContactsConfig$1$6) new Function2<String, Map<String, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.contact.ContactsConfigProviderImpl$getContactsConfig$1$6
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends String> map) {
                String event = str;
                Map<String, ? extends String> map2 = map;
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(map2, "map");
                TrackerAttributionWrapper.mobClickHelperOnEventV3(event, (Map<String, String>) map2, "com.ss.android.ugc.aweme.contact.ContactsConfigProviderImpl", "com.ss.android.ugc.aweme.contact.ContactsConfigProviderImpl$getContactsConfig$1$6", "invoke", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
                return Unit.INSTANCE;
            }
        };
        builder.LJIIIIZZ = SettingsManager.getInstance().getBooleanValue("auto_grant_uid_permission_by_contacts_kit_switch", true);
        builder.LJIIIZ = AFLambdaS396S0000000_38.get$arr$(149);
        return new ContactsInitParams(builder);
    }
}
