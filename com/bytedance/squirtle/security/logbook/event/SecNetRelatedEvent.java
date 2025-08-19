package com.bytedance.squirtle.security.logbook.event;

import X.AbstractC5747025u;
import X.AnonymousClass0262;
import X.AnonymousClass0263;
import X.AnonymousClass0265;
import X.C026V;
import X.C026X;
import X.C5633021k;
import X.C5745025s;
import X.C5752025z;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.dep.SecRulerAdapter;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class SecNetRelatedEvent extends AbstractC5747025u {
    public Map<String, String> LIZ;
    public Map<String, String> LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<Sequence<? extends AnonymousClass0265>>() { // from class: com.bytedance.squirtle.security.logbook.event.SecNetRelatedEvent$syncLog$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Sequence<? extends AnonymousClass0265> invoke() {
            Object objCreateFailure;
            final SecNetRelatedEvent secNetRelatedEvent = this.this$0;
            if (secNetRelatedEvent.LIZIZ == null) {
                secNetRelatedEvent.LIZIZ = new LinkedHashMap();
                List<String> list = AnonymousClass0262.LIZ.LJII().get(secNetRelatedEvent.LJ.LIZIZ.getHost());
                if (list != null) {
                    for (String str : list) {
                        Uri uri = secNetRelatedEvent.LJ.LIZIZ;
                        int i = 0;
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
                        int size = listSplit$default.size() - 1;
                        while (true) {
                            if (i < size) {
                                String queryParameter = uri.getQueryParameter((String) listSplit$default.get(i));
                                if (queryParameter != null) {
                                    try {
                                        objCreateFailure = Uri.parse(queryParameter);
                                        Intrinsics.checkExpressionValueIsNotNull(objCreateFailure, "Uri.parse(this)");
                                        Result.m1866constructorimpl(objCreateFailure);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.logbook.ev.SecNetRelatedEventKt", "visitByKeyPath", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    }
                                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                                        objCreateFailure = null;
                                    }
                                    uri = (Uri) objCreateFailure;
                                    if (uri != null) {
                                        i++;
                                    }
                                }
                            } else {
                                String queryParameter2 = uri.getQueryParameter((String) CollectionsKt___CollectionsKt.last(listSplit$default));
                                if (queryParameter2 != null && AnonymousClass0263.LIZ(queryParameter2)) {
                                    Map<String, String> map = secNetRelatedEvent.LIZIZ;
                                    if (map == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    map.put(str, queryParameter2);
                                }
                            }
                        }
                    }
                }
            }
            Map<String, String> map2 = secNetRelatedEvent.LIZIZ;
            if (map2 == null) {
                return SequencesKt__SequencesKt.emptySequence();
            }
            return SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(MapsKt___MapsKt.asSequence(map2), (SecNetRelatedEvent$generateSyncLog$1) new Function1<Map.Entry<? extends String, ? extends String>, Boolean>() { // from class: com.bytedance.squirtle.security.logbook.event.SecNetRelatedEvent$generateSyncLog$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Map.Entry<? extends String, ? extends String> entry) {
                    Object objCreateFailure2;
                    boolean zBooleanValue;
                    Boolean bool;
                    try {
                        objCreateFailure2 = C5633021k.LIZ(entry.getValue()).LIZJ();
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.squirtle.sec.logbook.ev.SecNetRelatedEvent$generateSyncLog$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure2)) {
                        objCreateFailure2 = null;
                    }
                    String str2 = (String) objCreateFailure2;
                    if (str2 != null && (bool = (Boolean) ((C026X) AnonymousClass0262.LIZ.LIZ.getValue()).LIZIZ(str2)) != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    return Boolean.valueOf(zBooleanValue);
                }
            }), new Function1<Map.Entry<? extends String, ? extends String>, AnonymousClass0265>() { // from class: com.bytedance.squirtle.security.logbook.event.SecNetRelatedEvent$generateSyncLog$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ AnonymousClass0265 invoke(Map.Entry<? extends String, ? extends String> entry) {
                    Map.Entry<? extends String, ? extends String> entry2 = entry;
                    return secNetRelatedEvent.LIZIZ(entry2.getKey(), entry2.getValue());
                }
            });
        }
    });
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new Function0<Sequence<? extends AnonymousClass0265>>() { // from class: com.bytedance.squirtle.security.logbook.event.SecNetRelatedEvent$asyncLog$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Sequence<? extends AnonymousClass0265> invoke() {
            final SecNetRelatedEvent secNetRelatedEvent = this.this$0;
            secNetRelatedEvent.LIZ();
            if (secNetRelatedEvent.LIZIZ == null && secNetRelatedEvent.LIZ == null) {
                return SequencesKt__SequencesKt.emptySequence();
            }
            secNetRelatedEvent.LIZ();
            Map<String, String> map = secNetRelatedEvent.LIZ;
            if (map == null) {
                Intrinsics.throwNpe();
            }
            Set mutableSet = SequencesKt___SequencesKt.toMutableSet(SequencesKt___SequencesKt.map(MapsKt___MapsKt.asSequence(map), new Function1<Map.Entry<? extends String, ? extends String>, AnonymousClass0265>() { // from class: com.bytedance.squirtle.security.logbook.event.SecNetRelatedEvent$generateAsyncLogInner$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ AnonymousClass0265 invoke(Map.Entry<? extends String, ? extends String> entry) {
                    Map.Entry<? extends String, ? extends String> entry2 = entry;
                    return secNetRelatedEvent.LIZIZ(entry2.getKey(), entry2.getValue());
                }
            }));
            CollectionsKt__MutableCollectionsKt.addAll(mutableSet, (Sequence) secNetRelatedEvent.LIZJ.getValue());
            if (AnonymousClass0262.LIZ.LIZ().isEmpty()) {
                return CollectionsKt___CollectionsKt.asSequence(mutableSet);
            }
            return SequencesKt___SequencesKt.filterNot(CollectionsKt___CollectionsKt.asSequence(mutableSet), (SecNetRelatedEvent$generateAsyncLog$1) new Function1<AnonymousClass0265, Boolean>() { // from class: com.bytedance.squirtle.security.logbook.event.SecNetRelatedEvent$generateAsyncLog$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(AnonymousClass0265 anonymousClass0265) {
                    AnonymousClass0265 anonymousClass02652 = anonymousClass0265;
                    String strLIZJ = anonymousClass02652.LJII;
                    String str = "";
                    if (strLIZJ == null) {
                        strLIZJ = C026V.LIZJ(anonymousClass02652.LIZ);
                        if (strLIZJ == null) {
                            strLIZJ = "";
                        }
                        anonymousClass02652.LJII = strLIZJ;
                    }
                    String str2 = anonymousClass02652.LJI;
                    if (str2 == null) {
                        String strLIZJ2 = C026V.LIZJ(anonymousClass02652.LJ);
                        if (strLIZJ2 != null) {
                            str = strLIZJ2;
                        }
                        anonymousClass02652.LJI = str;
                        str2 = str;
                    }
                    boolean z = false;
                    Map<String, ?> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("router_url", anonymousClass02652.LJ), TuplesKt.to("normalized_router_url", str2), TuplesKt.to("api", anonymousClass02652.LIZ), TuplesKt.to("normalized_api", strLIZJ), TuplesKt.to("relatedKeyPath", anonymousClass02652.LJFF));
                    Map<String, ? extends Object> map2 = AnonymousClass0262.LIZIZ;
                    if (map2 != null) {
                        mapMutableMapOf.putAll(map2);
                    }
                    List<C5752025z> listLIZ = AnonymousClass0262.LIZ.LIZ();
                    if (!(listLIZ instanceof Collection) || !listLIZ.isEmpty()) {
                        Iterator<T> it = listLIZ.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (SecRulerAdapter.LIZJ.LIZ(((C5752025z) it.next()).LIZ(), mapMutableMapOf)) {
                                z = true;
                                break;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
            });
        }
    });
    public final C5745025s LJ;

    public final void LIZ() {
        if (this.LIZ != null) {
            return;
        }
        this.LIZ = new LinkedHashMap();
        Set<String> queryParameterNames = this.LJ.LIZIZ.getQueryParameterNames();
        Intrinsics.checkExpressionValueIsNotNull(queryParameterNames, "rawData.uri.queryParameterNames");
        for (String query : queryParameterNames) {
            String queryParameter = this.LJ.LIZIZ.getQueryParameter(query);
            if (queryParameter != null && AnonymousClass0263.LIZ(queryParameter)) {
                Map<String, String> map = this.LIZ;
                if (map == null) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(query, "query");
                map.put(query, queryParameter);
            }
        }
    }

    public SecNetRelatedEvent(C5745025s c5745025s) {
        this.LJ = c5745025s;
    }

    public final AnonymousClass0265 LIZIZ(String str, String str2) {
        int iIntValue;
        C5745025s c5745025s = this.LJ;
        Uri uri = c5745025s.LIZIZ;
        String str3 = c5745025s.LIZJ;
        long j = c5745025s.LIZLLL;
        Integer num = AnonymousClass0262.LIZ.LJI().get(this.LJ.LIZIZ.getHost());
        if (num == null && (num = AnonymousClass0262.LIZ.LJI().get("__default")) == null) {
            iIntValue = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        } else {
            iIntValue = num.intValue();
        }
        AnonymousClass0265 anonymousClass0265 = new AnonymousClass0265(str2, uri, str3, j, j + iIntValue);
        anonymousClass0265.LJFF.add(str);
        return anonymousClass0265;
    }
}
