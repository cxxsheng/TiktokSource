package com.ss.android.ugc.aweme.social.images;

import X.C410370FwG;
import X.InterfaceC679930Qey;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.commercialize.model.PublishExtensionModel;
import com.ss.android.ugc.aweme.services.social.composer.slabs.User;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.ugc.aweme.commerce.Anchor;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes5.dex */
public final class ImageJumpHelper {
    public InterfaceC679930Qey LIZ;

    public static Anchor LIZ(String str) {
        PublishExtensionModel publishExtensionModelFromString = PublishExtensionModel.fromString(URLDecoder.decode(str));
        Anchor anchor = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
        anchor.setId(publishExtensionModelFromString.anchorId);
        anchor.setContent(publishExtensionModelFromString.anchorContent);
        anchor.setType(publishExtensionModelFromString.anchorBusinessType);
        anchor.setIcon(publishExtensionModelFromString.anchorIcon);
        anchor.setTag(publishExtensionModelFromString.anchorTag);
        anchor.setTitle(publishExtensionModelFromString.anchorTitle);
        anchor.setMpUrl(publishExtensionModelFromString.mpUrl);
        anchor.setOpenUrl(publishExtensionModelFromString.openUrl);
        anchor.setSource(publishExtensionModelFromString.source);
        anchor.setWebUrl(publishExtensionModelFromString.webUrl);
        anchor.setFrom("outer_add");
        return anchor;
    }

    public final void LIZIZ(Activity activity, String imageResourcesStr, String enterFrom, String shootWay, String str, String str2, String str3, User user, List<? extends AVChallenge> list, boolean z, boolean z2, String str4, int i, String str5, boolean z3, String str6, String str7) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imageResourcesStr, "imageResourcesStr");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        List list2 = (List) GsonProtectorUtils.fromJson(new Gson(), imageResourcesStr, new TypeToken<List<? extends InputImageResource>>() { // from class: X.0KgA
        }.getType());
        Intrinsics.checkNotNull(list2);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (!TextUtils.isEmpty(((InputImageResource) obj).getUrl())) {
                arrayList.add(obj);
            }
        }
        if (!C410370FwG.LIZ(arrayList)) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new ImageJumpHelper$jumpToImageEditingPage$1(this, activity, list2, str7, enterFrom, shootWay, str4, i, str5, str2, z3, str, str6, user, list, str3, z, z2, null), 3, null);
        } else if (!activity.isFinishing()) {
            activity.finish();
        }
    }
}
