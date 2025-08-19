package com.ss.android.ugc.aweme.shortvideo.edit.newcover.model;

import X.C0U52;
import X.C1371270lgA;
import X.C914700Znl;
import Y.AConsumerS105S0100000_18;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.imagetemplate.api.TemplatePanelApi;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes11.dex */
public final class RecentUseViewModel extends ViewModel {
    public NewTemplateViewModel a;
    public boolean d;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(403));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(402));
    public final NextLiveData<Pair<Boolean, List<C0U52>>> e = new NextLiveData<>();
    public final NextLiveData<PanelInfoModel> f = new NextLiveData<>();
    public final NextLiveData<List<C1371270lgA>> g = new NextLiveData<>();

    public final void Yk1() {
        Lazy lazy = TemplatePanelApi.LIZ;
        TemplatePanelApi.LIZIZ(false).retryWhen(new C914700Znl()).subscribeOn(Schedulers.from(ThreadPoolHelper.getBackgroundExecutor())).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS913S0100000_29(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR), 17), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 120), 17));
    }

    public final void Zk1(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.b.getValue(), null, null, new RecentUseViewModel$integrateCoverData$1(this, z, null), 3, null);
    }

    public static void al1(Map originRecord, boolean z, Map modelRecord) {
        Set set;
        Map mapEmptyMap;
        Map mapEmptyMap2;
        String str;
        Object obj;
        Intrinsics.checkNotNullParameter(originRecord, "originRecord");
        Intrinsics.checkNotNullParameter(modelRecord, "modelRecord");
        Object obj2 = modelRecord.get("cover_template");
        if (obj2 instanceof Set) {
            set = (Set) obj2;
        } else {
            set = null;
        }
        Object obj3 = originRecord.get("text_template");
        if (!(obj3 instanceof Map) || (mapEmptyMap = (Map) obj3) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        Object obj4 = modelRecord.get("text_template");
        if (!(obj4 instanceof Map) || (mapEmptyMap2 = (Map) obj4) == null) {
            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapEmptyMap2.entrySet()) {
            if (!mapEmptyMap.containsKey(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            } else {
                Map map = (Map) mapEmptyMap.get(entry.getKey());
                for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                    if (map != null) {
                        obj = map.get(entry2.getKey());
                    } else {
                        obj = null;
                    }
                    if (!Intrinsics.areEqual(obj, entry2.getValue())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }
        }
        if (set == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull(set)) == null) {
            str = "";
        }
        if (str.length() == 0 && linkedHashMap.isEmpty()) {
            return;
        }
        Lazy lazy = TemplatePanelApi.LIZ;
        TemplatePanelApi.LJIIIIZZ(str, linkedHashMap, Boolean.valueOf(z), false).subscribeOn(Schedulers.from(ThreadPoolHelper.getBackgroundExecutor())).subscribe(new AConsumerS105S0100000_18((Function1) AFLambdaS375S0000000_18.get$arr$(48), 17), new AConsumerS105S0100000_18((Function1) AFLambdaS375S0000000_18.get$arr$(49), 17));
    }
}
