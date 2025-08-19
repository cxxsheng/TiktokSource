package com.ss.android.ugc.aweme.pineapple;

import X.C1102370egS;
import X.C2255211D8q;
import X.C788130Up6;
import X.InterfaceC20236113zw;
import Y.AFunctionS479S0100000_48;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class RPServiceHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static InteractStickerStruct LJFF(Aweme aweme) {
        List<InteractStickerStruct> interactStickerStructs;
        Object obj = null;
        if (aweme == null || (interactStickerStructs = aweme.getInteractStickerStructs()) == null) {
            return null;
        }
        Iterator<T> it = interactStickerStructs.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((InteractStickerStruct) next).getType() == 24) {
                obj = next;
                break;
            }
        }
        return (InteractStickerStruct) obj;
    }

    public static boolean LIZ(C2255211D8q config) {
        Activity activity;
        boolean zX5;
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LJFF) {
            Context context = config.LIZ;
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            if (activity != null) {
                FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
                if (familiarTabService.getLandingService().isLandingFamiliarTab()) {
                    zX5 = familiarTabService.baseService().LLIIL(activity);
                } else {
                    C788130Up6.LIZ.getClass();
                    InterfaceC20236113zw interfaceC20236113zw = (InterfaceC20236113zw) C788130Up6.LJFF(InterfaceC20236113zw.class, (LifecycleOwner) activity);
                    if (interfaceC20236113zw != null) {
                        zX5 = interfaceC20236113zw.x5(activity);
                    }
                }
                if (zX5) {
                    return true;
                }
            }
            C1102370egS.LIZ("canShowRedPacketAfterPublish: false");
            return false;
        }
        return true;
    }

    public static String LIZJ(Aweme aweme) {
        String str;
        AVUploadMiscInfoStruct uploadMiscInfoStruct;
        String str2;
        AVUploadMiscInfoStruct uploadMiscInfoStruct2;
        String strOptString = null;
        if (aweme != null && (uploadMiscInfoStruct2 = aweme.getUploadMiscInfoStruct()) != null) {
            str = uploadMiscInfoStruct2.activityFeedJson;
        } else {
            str = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            if (aweme != null && (uploadMiscInfoStruct = aweme.getUploadMiscInfoStruct()) != null && (str2 = uploadMiscInfoStruct.activityFeedJson) != null) {
                try {
                    strOptString = new JSONObject(new JSONObject(str2).optString("first_custom_sticker")).optString("answer_to_question_aweme_id");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin1.rp", "gancjpar", "java/lang/Exception", ProfileManager.VERSION);
                    return LIZLLL(aweme);
                }
            }
            if (StringUtilsKt.isNonNullOrEmpty(strOptString)) {
                return strOptString;
            }
        }
        return LIZLLL(aweme);
    }

    public static String LIZLLL(Aweme aweme) {
        String extra;
        boolean z;
        AnchorInfo anchorInfo;
        String extra2;
        AnchorInfo anchorInfo2;
        String strOptString = null;
        if (aweme != null && (anchorInfo2 = aweme.getAnchorInfo()) != null) {
            extra = anchorInfo2.getExtra();
        } else {
            extra = null;
        }
        if (extra != null && extra.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (extra2 = anchorInfo.getExtra()) != null) {
            try {
                strOptString = new JSONObject(new JSONObject(extra2).optString("first_custom_sticker")).optString("answer_to_question_aweme_id");
                return strOptString;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin1.rp", "gancjparol", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return strOptString;
    }

    public static Observable LJ(final String str, final boolean z) {
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        if (awemeById == null) {
            Observable map = Observable.fromCallable(new Callable() { // from class: X.024R
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return DetailFeedManager.LIZLLL(str, "");
                }
            }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).map(new AFunctionS479S0100000_48((Function1) new Function1<Aweme, Triple<? extends String, ? extends Aweme, ? extends Boolean>>() { // from class: com.ss.android.ugc.aweme.pineapple.RPServiceHelper$getAwemeFromLocalOrNet$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Triple<? extends String, ? extends Aweme, ? extends Boolean> invoke(Aweme aweme) {
                    Aweme it = aweme;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new Triple<>(str, it, Boolean.valueOf(z));
                }
            }, 23));
            Intrinsics.checkNotNull(map);
            return map;
        }
        Observable observableJust = Observable.just(new Triple(str, awemeById, Boolean.valueOf(z)));
        Intrinsics.checkNotNull(observableJust);
        return observableJust;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r8, java.lang.Boolean r9, java.lang.String r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pineapple.RPServiceHelper.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Boolean, java.lang.String, boolean):java.util.Map");
    }
}
