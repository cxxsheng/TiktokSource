package com.ss.android.ugc.aweme.welfare;

import X.C1104260ejV;
import X.C1690660tzJ;
import X.C544901xc;
import X.InterfaceC1659530tB6;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes19.dex */
public final class WelfareSunlightComponent extends AbsFeedComponent {
    public C1104260ejV j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "WelfareSunlightComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        super.onDestroyView();
        WelfareSunlightTaskManager welfareSunlightTaskManager = WelfareSunlightTaskManager.LIZ;
        ConcurrentHashMap<String, WelfareSunlightComponent> concurrentHashMap = WelfareSunlightTaskManager.LIZJ;
        if (!Intrinsics.areEqual(this, concurrentHashMap.get("WelfareSunlightComponent"))) {
            return;
        }
        concurrentHashMap.clear();
        WelfareSunlightTaskManager.LIZIZ.clear();
        WelfareSunlightTaskManager.LIZ();
        WelfareSunlightConst$UploadReason welfareSunlightConst$UploadReason = WelfareSunlightConst$UploadReason.QUIT;
        C1104260ejV c1104260ejV = this.j;
        if (c1104260ejV == null) {
            Intrinsics.throwUninitializedPropertyAccessException("welfareTaskParam");
            c1104260ejV = null;
        }
        welfareSunlightTaskManager.LIZLLL(welfareSunlightConst$UploadReason, c1104260ejV);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WelfareSunlightComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        WelfareSunlightTaskManager.LJIIIIZZ = true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        WelfareSunlightTaskManager.LJIIIIZZ = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        long jLongValue;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        Integer intOrNull4;
        Integer intOrNull5;
        Long longOrNull;
        if (!Intrinsics.areEqual(this, WelfareSunlightTaskManager.LIZJ.get("WelfareSunlightComponent"))) {
            return;
        }
        String str = this.a.getFeedParamP().extra.get("url");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        HashMap map = (HashMap) C544901xc.LIZ(Uri.parse(str));
        String str3 = (String) map.get("enter_from");
        if (str3 == null) {
            str3 = "";
        }
        String str4 = (String) map.get("refer");
        if (str4 == null) {
            str4 = "";
        }
        String str5 = (String) map.get("watch_duration");
        if (str5 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str5)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        String str6 = (String) map.get("sunshine");
        if (str6 != null && (intOrNull5 = StringsKt__StringNumberConversionsKt.toIntOrNull(str6)) != null) {
            iIntValue = intOrNull5.intValue();
        } else {
            iIntValue = 0;
        }
        String str7 = (String) map.get("period_allowed_completed_times");
        if (str7 != null && (intOrNull4 = StringsKt__StringNumberConversionsKt.toIntOrNull(str7)) != null) {
            iIntValue2 = intOrNull4.intValue();
        } else {
            iIntValue2 = 0;
        }
        String str8 = (String) map.get("request_method");
        if (str8 != null && (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(str8)) != null) {
            iIntValue3 = intOrNull3.intValue();
        } else {
            iIntValue3 = 0;
        }
        String str9 = (String) map.get("show_button");
        if (str9 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str9)) != null) {
            iIntValue4 = intOrNull2.intValue();
        } else {
            iIntValue4 = 0;
        }
        String str10 = (String) map.get("task_id");
        if (str10 == null) {
            str10 = "";
        }
        String str11 = (String) map.get(Scene.SCENE_SERVICE);
        if (str11 != null) {
            str2 = str11;
        }
        String str12 = (String) map.get("timeout");
        if (str12 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str12)) != null) {
            iIntValue5 = intOrNull.intValue();
        } else {
            iIntValue5 = 5;
        }
        this.j = new C1104260ejV(jLongValue, str3, iIntValue, iIntValue2, str4, str10, str2, iIntValue3, iIntValue4, iIntValue5);
        WelfareSunlightTaskManager.LIZ();
        WelfareSunlightTaskManager.LJ = 0;
        WelfareSunlightTaskManager.LJFF = 0;
        WelfareSunlightTaskManager.LJI = 0;
        WelfareSunlightTaskManager.LJII = false;
        WelfareSunlightTaskManager.LIZLLL.clear();
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        C1104260ejV c1104260ejV = this.j;
        if (c1104260ejV == null) {
            Intrinsics.throwUninitializedPropertyAccessException("welfareTaskParam");
            c1104260ejV = null;
        }
        WelfareSunlightTaskManager.LIZJ(fragmentActivityLJJLIIJ, c1104260ejV);
    }
}
