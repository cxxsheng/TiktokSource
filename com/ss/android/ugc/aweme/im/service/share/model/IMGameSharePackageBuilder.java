package com.ss.android.ugc.aweme.im.service.share.model;

import android.os.BaseBundle;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class IMGameSharePackageBuilder extends SharePackage.Builder {
    public int LJIIL = -1;
    public final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(281));

    public final IMGameSharePackage LJIIIIZZ() {
        String str;
        int i;
        itemType("game_share_invite");
        int i2 = this.LJIIL;
        String str2 = "";
        if (i2 != 0) {
            if (i2 != 1) {
                str = "";
            } else {
                str = "from_camp";
            }
        } else {
            str = "from_game";
        }
        LIZJ("invite_type", str);
        LIZLLL("should_refresh_status", true);
        LJIIIZ(1, "refresh_time_interval_type");
        if (this.LJIIJ.get("scheme_domain") == null) {
            int i3 = this.LJIIL;
            if (i3 == 0 || i3 != 1) {
                LJIIIZ(2, "scheme_domain");
                LJIIIZ(1, "scheme_type");
            } else {
                LJIIIZ(1, "scheme_domain");
                LJIIIZ(0, "scheme_type");
            }
        }
        int i4 = this.LJIIL;
        if (i4 == 0) {
            LIZLLL("should_check_app_exists", true);
        } else if (i4 == 1) {
            LIZLLL("should_check_app_exists", false);
        }
        String string = this.LJIIJ.getString(Constants.PACKAGE_NAME);
        if (string != null) {
            str2 = string;
        }
        LIZJ("app_name", str2);
        int i5 = this.LJIIL;
        if (i5 != 0 && i5 == 1) {
            i = 9702;
        } else {
            i = 9701;
        }
        LJIIIZ(i, "aweme_type");
        LIZLLL("from_third_part", true);
        this.LJIIJ.putBundle("invite_share_biz_extra", (Bundle) this.LJIILIIL.getValue());
        return new IMGameSharePackage(this);
    }

    public final void LJIIJ(String str) throws JSONException {
        if (str == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof String) {
                    Intrinsics.checkNotNull(next);
                    LIZJ(next, (String) obj);
                } else if (obj instanceof Integer) {
                    Intrinsics.checkNotNull(next);
                    LJIIIZ(((Number) obj).intValue(), next);
                } else if (obj instanceof Boolean) {
                    Intrinsics.checkNotNull(next);
                    LIZLLL(next, ((Boolean) obj).booleanValue());
                }
                if (Intrinsics.areEqual(next, "invite_share_from")) {
                    this.LJIIL = JSONObjectProtectorUtils.getInt(jSONObject, next);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.sha.mo.img3", "extrasFromJson$im_export_release", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e(e);
        }
    }

    public final void LJIIL(String str) throws JSONException {
        if (str == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Object obj = jSONObject.get(key);
                if (obj instanceof String) {
                    Intrinsics.checkNotNull(key);
                    LJIIJJI(key, (String) obj);
                } else if (obj instanceof Integer) {
                    Intrinsics.checkNotNull(key);
                    int iIntValue = ((Number) obj).intValue();
                    Intrinsics.checkNotNullParameter(key, "key");
                    ((Bundle) this.LJIILIIL.getValue()).putInt(key, iIntValue);
                } else if (obj instanceof Boolean) {
                    Intrinsics.checkNotNull(key);
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    Intrinsics.checkNotNullParameter(key, "key");
                    ((Bundle) this.LJIILIIL.getValue()).putBoolean(key, zBooleanValue);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.sha.mo.img3", "shexfj", "java/lang/Exception", ProfileManager.VERSION);
            PlatformAbility.LIZIZ.getLocalTest().LJ();
            IMLog.e("shareExtraJson", e);
        }
    }

    public final void LJIIIZ(int i, String str) {
        this.LJIIJ.putInt(str, i);
    }

    public final void LJIIJJI(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((BaseBundle) this.LJIILIIL.getValue()).putString(key, value);
    }
}
