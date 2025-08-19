package com.ss.android.ugc.aweme.im.business.chat.feature.playpanel;

import X.C1729800v0R;
import X.C1729830v0U;
import X.C1729850v0W;
import X.C1748690vUu;
import Y.AConsumerS121S0100000_34;
import Y.AFunctionS466S0100000_34;
import Y.AOSubscribeS374S0200000_34;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import android.util.LruCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.playpanel.PlayPanelMatchParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS12S1500000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FeaturePanelDataManager {
    public static C1729850v0W LIZJ;
    public static final FeaturePanelDataManager LIZ = new FeaturePanelDataManager();
    public static final Map<String, C1729850v0W> LIZIZ = new LinkedHashMap();
    public static final LruCache<String, Bitmap> LIZLLL = new LruCache<>(3);

    public final synchronized List<C1729830v0U> LIZ(InputPanelParams params, boolean z) {
        List<C1729830v0U> listLIZ;
        String conversationId;
        SessionInfo sessionInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        SessionInfo sessionInfo2 = params.LIZ;
        String conversationId2 = sessionInfo2.getConversationId();
        Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
        Map<String, C1729850v0W> map = LIZIZ;
        C1729850v0W c1729850v0W = (C1729850v0W) ((LinkedHashMap) map).get(conversationId2);
        if (c1729850v0W == null) {
            c1729850v0W = new C1729850v0W();
            map.put(conversationId2, c1729850v0W);
        }
        C1729800v0R c1729800v0R = c1729850v0W.LIZ;
        listLIZ = null;
        if (c1729800v0R != null && (sessionInfo = c1729800v0R.LIZ) != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        if (Intrinsics.areEqual(conversationId, sessionInfo2.getConversationId())) {
            C1729800v0R c1729800v0R2 = c1729850v0W.LIZ;
            if (c1729800v0R2 != null) {
                c1729800v0R2.LIZ = sessionInfo2;
            }
        } else {
            c1729850v0W.LIZ = new C1729800v0R(sessionInfo2);
        }
        C1729800v0R c1729800v0R3 = c1729850v0W.LIZ;
        if (c1729800v0R3 != null) {
            listLIZ = c1729800v0R3.LIZ(params, z);
        }
        return listLIZ;
    }

    public static void LIZJ(String resultString, List list, Context context, SessionInfo sessionInfo, Function1 callback) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(resultString, "resultString");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                PlayPanelMatchParam playPanelMatchParam = (PlayPanelMatchParam) obj;
                if (C1748690vUu.LIZ(playPanelMatchParam.getResource()) && C1748690vUu.LIZ(playPanelMatchParam.getKey())) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        HashMap map = new HashMap();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                PlayPanelMatchParam playPanelMatchParam2 = (PlayPanelMatchParam) it.next();
                Bitmap bitmap = LIZLLL.get(playPanelMatchParam2.getResource());
                if (bitmap != null) {
                    String key = playPanelMatchParam2.getKey();
                    if (key == null) {
                        key = "";
                    }
                    map.put(key, bitmap);
                }
            }
        }
        LIZIZ(map, resultString, list, context, sessionInfo, callback);
        if (arrayList != null && !arrayList.isEmpty()) {
            if (arrayList.size() == map.size()) {
                IMLog2.LJIIJ(IMModuleTag.FeturePanel, "all Bitmap is cache", null);
                return;
            }
            final HashMap map2 = new HashMap();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Observable observableCreate = Observable.create(new AOSubscribeS374S0200000_34(context, (PlayPanelMatchParam) it2.next(), 0));
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                arrayList2.add(observableCreate);
            }
            Observable.zip(arrayList2, new AFunctionS466S0100000_34(new Function1<Object[], Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.playpanel.FeaturePanelDataManager$loadWithImageText$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr) {
                    Pair pair;
                    Object[] ret = objArr;
                    Intrinsics.checkNotNullParameter(ret, "ret");
                    HashMap<String, Bitmap> map3 = map2;
                    for (Object obj2 : ret) {
                        if ((obj2 instanceof Pair) && (pair = (Pair) obj2) != null) {
                            map3.put(pair.getFirst(), pair.getSecond());
                        } else {
                            IMLog2.LIZJ(IMModuleTag.FeturePanel, "ret forEach is Null");
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, 7)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS12S1500000_34(map2, (HashMap<String, Bitmap>) resultString, (String) list, (List<PlayPanelMatchParam>) context, (Context) sessionInfo, (SessionInfo) callback, (Function1<? super SpannableStringBuilder, Unit>) 0), 36), new AConsumerS121S0100000_34(AFLambdaS365S0000000_12.get$arr$(331), 36));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.util.HashMap r15, java.lang.String r16, java.util.List r17, android.content.Context r18, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r19, kotlin.jvm.functions.Function1 r20) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.playpanel.FeaturePanelDataManager.LIZIZ(java.util.HashMap, java.lang.String, java.util.List, android.content.Context, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo, kotlin.jvm.functions.Function1):void");
    }
}
