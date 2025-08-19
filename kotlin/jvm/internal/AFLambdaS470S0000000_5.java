package kotlin.jvm.internal;

import X.C268840AYt;
import X.C270860Acj;
import X.C652010Pb2;
import android.text.TextUtils;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewGuide;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes51.dex */
public class AFLambdaS470S0000000_5 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(7);
    public final int $t;

    public static AFLambdaS470S0000000_5 get$arr$(int i) {
        AFLambdaS470S0000000_5 aFLambdaS470S0000000_5 = (AFLambdaS470S0000000_5) arr$.get(i);
        if (aFLambdaS470S0000000_5 != null) {
            return aFLambdaS470S0000000_5;
        }
        arr$.compareAndSet(i, null, new AFLambdaS470S0000000_5(i));
        return (AFLambdaS470S0000000_5) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS470S0000000_5(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS470S0000000_5 aFLambdaS470S0000000_5, Object obj, Object obj2, Object obj3) {
        List musicList = (List) obj;
        List data = (List) obj2;
        C270860Acj secondLevelTabData = (C270860Acj) obj3;
        Intrinsics.checkNotNullParameter(musicList, "musicList");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        data.addAll(secondLevelTabData.LJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS470S0000000_5 aFLambdaS470S0000000_5, Object obj, Object obj2, Object obj3) {
        ((Number) obj2).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preLoadMvResource ");
        sb.append((C268840AYt) obj);
        C652010Pb2.LIZLLL(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS470S0000000_5 aFLambdaS470S0000000_5, Object obj, Object obj2, Object obj3) {
        C268840AYt c268840AYt = (C268840AYt) obj;
        ((Number) obj2).intValue();
        if (c268840AYt != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sei update mvInfo:");
            sb.append(c268840AYt);
            C652010Pb2.LIZLLL(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS470S0000000_5 aFLambdaS470S0000000_5, Object obj, Object obj2, Object obj3) {
        List musicList = (List) obj;
        List data = (List) obj2;
        C270860Acj secondLevelTabData = (C270860Acj) obj3;
        Intrinsics.checkNotNullParameter(musicList, "musicList");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        data.addAll(musicList);
        if (!secondLevelTabData.LJIIIZ) {
            KtvMusic ktvMusic = new KtvMusic(0L, "0", "", "", 3, "", null, 0L, 0.0f, null, null, "", null, null, "", false, null, null, null, null, null, null, 0, "", 0L, null, 0, null, null, null, null, null, null);
            Object[] objArr = 0 == true ? 1 : 0;
            Object[] objArr2 = 0 == true ? 1 : 0;
            Object[] objArr3 = 0 == true ? 1 : 0;
            MusicPanel musicPanel = new MusicPanel(ktvMusic, 0, null, 0 == true ? 1 : 0, objArr, objArr2, objArr3, 536870908);
            musicPanel.setDummyFooter(true);
            data.add(musicPanel);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS470S0000000_5 aFLambdaS470S0000000_5, Object obj, Object obj2, Object obj3) {
        List musicList = (List) obj;
        List data = (List) obj2;
        C270860Acj secondLevelTabData = (C270860Acj) obj3;
        Intrinsics.checkNotNullParameter(musicList, "musicList");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        data.addAll(musicList);
        if (!secondLevelTabData.LJIIIZ) {
            KtvMusic ktvMusic = new KtvMusic(0L, "0", "", "", 3, "", null, 0L, 0.0f, null, null, "", null, null, "", false, null, null, null, null, null, null, 0, "", 0L, null, 0, null, null, null, null, null, null);
            Object[] objArr = 0 == true ? 1 : 0;
            Object[] objArr2 = 0 == true ? 1 : 0;
            Object[] objArr3 = 0 == true ? 1 : 0;
            MusicPanel musicPanel = new MusicPanel(ktvMusic, 0, null, 0 == true ? 1 : 0, objArr, objArr2, objArr3, 536870908);
            musicPanel.setDummyFooter(true);
            data.add(musicPanel);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS470S0000000_5 aFLambdaS470S0000000_5, Object obj, Object obj2, Object obj3) {
        List musicList = (List) obj;
        List data = (List) obj2;
        C270860Acj secondLevelTabData = (C270860Acj) obj3;
        Intrinsics.checkNotNullParameter(musicList, "musicList");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        data.addAll(musicList);
        if (!secondLevelTabData.LJIIIZ) {
            KtvMusic ktvMusic = new KtvMusic(0L, "0", "", "", 3, "", null, 0L, 0.0f, null, null, "", null, null, "", false, null, null, null, null, null, null, 0, "", 0L, null, 0, null, null, null, null, null, null);
            Object[] objArr = 0 == true ? 1 : 0;
            Object[] objArr2 = 0 == true ? 1 : 0;
            Object[] objArr3 = 0 == true ? 1 : 0;
            MusicPanel musicPanel = new MusicPanel(ktvMusic, 0, null, 0 == true ? 1 : 0, objArr, objArr2, objArr3, 536870908);
            musicPanel.setDummyFooter(true);
            data.add(musicPanel);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS470S0000000_5 aFLambdaS470S0000000_5, Object obj, Object obj2, Object obj3) {
        Integer numValueOf;
        String str;
        String tip;
        String str2;
        PreviewExposeData previewExposeData;
        PreviewGuide previewGuide;
        PreviewExposeData previewExposeData2;
        PreviewGuide previewGuide2;
        EpisodeExtraInfo episodeExtraInfo;
        EpisodeMod episodeMod;
        Room room = (Room) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        String tip2 = null;
        if (room != null && (episodeExtraInfo = room.episodeExtra) != null && (episodeMod = episodeExtraInfo.mod) != null) {
            numValueOf = Integer.valueOf(episodeMod.episodeStage);
        } else {
            numValueOf = null;
        }
        if (zBooleanValue2) {
            str = "点击进入";
        } else {
            str = "点击观看";
        }
        if (numValueOf != null && (1 == numValueOf.intValue() || 2 == numValueOf.intValue())) {
            if (zBooleanValue) {
                if (room != null && (previewExposeData2 = room.exposeData) != null && (previewGuide2 = previewExposeData2.getPreviewGuide()) != null) {
                    tip = previewGuide2.getTip();
                } else {
                    tip = null;
                }
                if (!TextUtils.isEmpty(tip)) {
                    if (room != null && (previewExposeData = room.exposeData) != null && (previewGuide = previewExposeData.getPreviewGuide()) != null) {
                        tip2 = previewGuide.getTip();
                    }
                    Intrinsics.checkNotNull(tip2);
                    return tip2;
                }
                if (zBooleanValue2) {
                    if (1 == numValueOf.intValue()) {
                        str2 = "直播间";
                    } else {
                        str2 = "首播间";
                    }
                } else if (1 == numValueOf.intValue()) {
                    str2 = "直播";
                } else {
                    str2 = "首播";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(str2);
                return StringBuilderCache.release(sb);
            }
            if (1 == numValueOf.intValue()) {
                return "直播已结束";
            }
            return "首播已结束";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("节目");
        return StringBuilderCache.release(sb2);
    }
}
