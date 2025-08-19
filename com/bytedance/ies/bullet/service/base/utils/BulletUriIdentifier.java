package com.bytedance.ies.bullet.service.base.utils;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(level = DeprecationLevel.WARNING, message = "not recommend", replaceWith = @ReplaceWith(expression = "BulletLoadUriIdentifier", imports = {}))
/* loaded from: classes20.dex */
public final class BulletUriIdentifier extends Identifier {
    public final Uri LJ;

    @Override // com.bytedance.ies.bullet.service.base.utils.Identifier
    public final String LIZIZ() {
        Uri uri = this.LJ;
        if (uri != null) {
            if (Intrinsics.areEqual(uri.getAuthority(), "channel") && getKitType() == KitType.LYNX) {
                String cdn = ExtKt.getCDN(uri, "default_bid");
                if (cdn != null) {
                    uri = Uri.parse(cdn);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(it)");
                }
                return ExtKt.removeQuery(uri);
            }
            String string = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "{\n                Uri.Bu….toString()\n            }");
            return string;
        }
        return "";
    }

    @Override // com.bytedance.ies.bullet.service.base.utils.Identifier
    public KitType getKitType() {
        String scheme;
        Uri uri = this.LJ;
        if (uri != null && (scheme = uri.getScheme()) != null) {
            int iHashCode = scheme.hashCode();
            if (iHashCode != -1772600516) {
                if (iHashCode != 3213448) {
                    if (iHashCode == 99617003 && scheme.equals("https")) {
                        return KitType.WEB;
                    }
                } else if (scheme.equals("http")) {
                    return KitType.WEB;
                }
            } else if (scheme.equals("lynxview")) {
                return KitType.LYNX;
            }
        }
        return KitType.UNKNOWN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BulletUriIdentifier(Uri uri) {
        Object objCreateFailure;
        super(uri);
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!Intrinsics.areEqual(uri.getScheme(), "https") && !Intrinsics.areEqual(uri.getScheme(), "http")) {
            try {
                String strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(uri, "url");
                if (strSafeGetQueryParameter != null) {
                    objCreateFailure = Uri.parse(strSafeGetQueryParameter);
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.ba.ut.bul32", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            uri = (Uri) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
        }
        this.LJ = uri;
    }
}
