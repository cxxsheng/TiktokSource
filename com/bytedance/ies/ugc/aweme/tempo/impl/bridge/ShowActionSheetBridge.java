package com.bytedance.ies.ugc.aweme.tempo.impl.bridge;

import X.AbstractC812540VnN;
import X.C1868210ybg;
import X.C540830L2w;
import X.C814310VqE;
import Y.ADListenerS698S0100000_4;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.ies.ugc.aweme.script.core.FunctionToken;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS196S0101000_2;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ShowActionSheetBridge extends AbstractC812540VnN {
    @Override // X.AbstractC812540VnN
    public final Object LIZ(List<?> list) {
        Object orNull;
        Map map;
        Object orNull2;
        FunctionToken functionToken;
        Object obj;
        String str;
        Object obj2;
        String str2;
        Object obj3;
        List list2;
        Context context;
        Map map2;
        String str3;
        String str4;
        boolean z;
        String str5;
        if (list == null) {
            orNull = null;
        } else {
            try {
                orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.tem1.im.br.sho103", "h", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C814310VqE.LIZ(thM1869exceptionOrNullimpl);
                    return Boolean.FALSE;
                }
                throw new KotlinNothingValueException();
            }
        }
        if (orNull instanceof Map) {
            map = (Map) orNull;
        } else {
            map = null;
        }
        if (list == null) {
            orNull2 = null;
        } else {
            orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 1);
        }
        if (orNull2 instanceof FunctionToken) {
            functionToken = (FunctionToken) orNull2;
        } else {
            functionToken = null;
        }
        if (map == null) {
            obj = null;
        } else {
            obj = map.get("subtitle");
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (map == null) {
            obj2 = null;
        } else {
            obj2 = map.get(MiPushMessage.KEY_TITLE);
        }
        if (obj2 instanceof String) {
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        if (map == null) {
            obj3 = null;
        } else {
            obj3 = map.get("actions");
        }
        if (obj3 instanceof List) {
            list2 = (List) obj3;
        } else {
            list2 = null;
        }
        if (list2 != null && !list2.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            int size = list2.size();
            int i = 0;
            while (true) {
                String str6 = "default";
                if (i >= size) {
                    break;
                }
                Object obj4 = list2.get(i);
                if (obj4 instanceof Map) {
                    map2 = (Map) obj4;
                } else {
                    map2 = null;
                }
                if (map2 != null) {
                    Object obj5 = map2.get(MiPushMessage.KEY_TITLE);
                    if (obj5 instanceof String) {
                        str3 = (String) obj5;
                    } else {
                        str3 = null;
                    }
                    Object obj6 = map2.get("type");
                    if (obj6 instanceof String) {
                        str4 = (String) obj6;
                    } else {
                        str4 = null;
                    }
                    if (str4 != null && str4.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        str6 = str4;
                    }
                    Object obj7 = map2.get("subtitle");
                    if (obj7 instanceof String) {
                        str5 = (String) obj7;
                    } else {
                        str5 = null;
                    }
                    C540830L2w c540830L2w = new C540830L2w();
                    c540830L2w.LIZ = str3;
                    Intrinsics.checkNotNullParameter(str6, "<set-?>");
                    c540830L2w.LIZJ = str6;
                    c540830L2w.LIZIZ = str5;
                    arrayList.add(c540830L2w);
                }
                i++;
            }
            C1868210ybg c1868210ybg = this.LIZ;
            if (c1868210ybg != null) {
                context = c1868210ybg.LIZLLL;
            } else {
                context = null;
            }
            if (context != null && (context instanceof FragmentActivity)) {
                ALambdaS485S0200000_12 aLambdaS485S0200000_12 = new ALambdaS485S0200000_12(functionToken, this, 9);
                ALambdaS537S0200000_12 aLambdaS537S0200000_12 = new ALambdaS537S0200000_12(functionToken, this, 12);
                DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
                duxActionSheetBuilder.LIZ = str2;
                duxActionSheetBuilder.LIZIZ = str;
                Iterator it = arrayList.iterator();
                int i2 = 0;
                while (true) {
                    String str7 = "";
                    if (it.hasNext()) {
                        Object next = it.next();
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C540830L2w c540830L2w2 = (C540830L2w) next;
                        String str8 = c540830L2w2.LIZJ;
                        if (str8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("type");
                            str8 = null;
                        }
                        if (Intrinsics.areEqual(str8, "default")) {
                            duxActionSheetBuilder.addAction(c540830L2w2.LIZ, c540830L2w2.LIZIZ, new ALambdaS196S0101000_2(aLambdaS485S0200000_12, (Function1<? super Integer, Unit>) i2, 0));
                        } else {
                            String str9 = c540830L2w2.LIZJ;
                            if (str9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("type");
                                str9 = null;
                            }
                            if (Intrinsics.areEqual(str9, "warn")) {
                                String str10 = c540830L2w2.LIZ;
                                if (str10 != null) {
                                    str7 = str10;
                                }
                                duxActionSheetBuilder.addHighlightAction(str7, new ALambdaS196S0101000_2(aLambdaS485S0200000_12, (Function1<? super Integer, Unit>) i2, 1));
                            }
                        }
                        i2 = i3;
                    } else {
                        DuxActionSheet duxActionSheetBuild = duxActionSheetBuilder.build();
                        duxActionSheetBuild.addOnDismissListener(new ADListenerS698S0100000_4(aLambdaS537S0200000_12, 0));
                        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                        Intrinsics.checkNotNull(supportFragmentManager);
                        duxActionSheetBuild.show(supportFragmentManager, "");
                        return Boolean.TRUE;
                    }
                }
            } else {
                return Boolean.FALSE;
            }
        } else {
            return Boolean.FALSE;
        }
    }
}
