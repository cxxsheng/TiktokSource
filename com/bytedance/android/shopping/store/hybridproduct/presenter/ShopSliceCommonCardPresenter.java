package com.bytedance.android.shopping.store.hybridproduct.presenter;

import X.C0NN8;
import X.C0NN9;
import X.C0NNA;
import X.C0NNC;
import X.C0NNF;
import X.C596600NLj;
import X.C597110NNi;
import X.C597870NQg;
import X.C601730Nc8;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.utils.playable.PlayAbleType;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopSliceCommonCardPresenter extends QFragmentPresenter implements C0NN9 {
    public final C597870NQg a;
    public final ECStoreViewModel b;
    public final C0NNC c;
    public final Lazy d;
    public C597110NNi e;
    public String f;
    public final Lazy g;
    public C0NNF h;
    public final float i;
    public boolean j;

    @Override // X.C0NN9
    public final void LJJIJ() {
    }

    @Override // X.C0NN9
    public final Rect LJJLIIIIJ() {
        return null;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PlayState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PlayState[] $VALUES;
        public static final PlayState DEFAULT;
        public static final PlayState PLAY;
        public static final PlayState STOP;
        public final int value;

        public static EnumEntries<PlayState> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static PlayState[] values() {
            return (PlayState[]) $VALUES.clone();
        }

        static {
            PlayState playState = new PlayState("DEFAULT", 0, 0);
            DEFAULT = playState;
            PlayState playState2 = new PlayState("PLAY", 1, 1);
            PLAY = playState2;
            PlayState playState3 = new PlayState("STOP", 2, 2);
            STOP = playState3;
            PlayState[] playStateArr = {playState, playState2, playState3};
            $VALUES = playStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(playStateArr);
        }

        public static PlayState valueOf(String str) {
            return (PlayState) Enum.valueOf(PlayState.class, str);
        }

        public PlayState(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @Override // X.C0NN9
    public final void LJJIFFI() {
        C0NNA.LIZ(this);
    }

    @Override // X.C0NN9
    public final void LJJIJIIJIL() {
        C0NNA.LIZJ(this);
    }

    @Override // X.C0NN9
    public final void LJJLIIIJ() {
        C0NNA.LIZIZ(this);
    }

    @Override // X.C0NN9
    public final PlayAbleType LJLJJLL() {
        return PlayAbleType.OTHER;
    }

    @Override // X.C0NN9
    public final C0NNF LJLL() {
        return this.h;
    }

    @Override // X.C0NN9
    public final boolean isPlaying() {
        return this.j;
    }

    @Override // X.C0NN9
    public final void pausePlay() {
        LJJIFFI();
    }

    @Override // X.C0NN9
    public final void LIZLLL() {
        LJJJLL();
        LJJLIIIJ();
    }

    @Override // X.C0NN9
    public final void stopPlay() {
        LJJLIIIJILLIZJL();
        LJJIJIIJIL();
    }

    @Override // X.C0NN9
    public final void LJJJLL() {
        if (this.j) {
            return;
        }
        this.j = true;
        LLJJL(PlayState.PLAY);
    }

    @Override // X.C0NN9
    public final void LJJLIIIJILLIZJL() {
        if (!this.j) {
            return;
        }
        this.j = false;
        LLJJL(PlayState.STOP);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        SlcTemplateViewInfo slcTemplateViewInfo;
        SlcTemplateContext templateContext;
        super.onUnBind();
        C597870NQg c597870NQg = this.a;
        if (c597870NQg != null && (slcTemplateViewInfo = c597870NQg.LIZ) != null && (templateContext = slcTemplateViewInfo.getTemplateContext()) != null) {
            templateContext.unregisterTemplateService(this.f);
        }
    }

    @Override // X.C0NN9
    public final void U1(C0NN8 c0nn8) {
        this.h = c0nn8;
    }

    @Override // X.C0NN9
    public final List<C0NN9> LJJJJIZL(Rect visibleArea) {
        SlcTemplateViewInfo slcTemplateViewInfo;
        View view;
        float f;
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        C597870NQg c597870NQg = this.a;
        if (c597870NQg != null && (slcTemplateViewInfo = c597870NQg.LIZ) != null && (view = slcTemplateViewInfo.getView()) != null) {
            if (this.j) {
                f = this.i;
            } else {
                f = 0.8f;
            }
            if (!C596600NLj.LIZ(view, visibleArea, f)) {
                C0NNA.LJFF(this);
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return CollectionsKt__CollectionsJVMKt.listOf(this);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LLJJL(PlayState playState) {
        SlcTemplateViewInfo slcTemplateViewInfo;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("测试播放范围:轻览卖点测试");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currntId:");
        sb.append(this.f);
        sb.append(",updatePlayStates: ");
        sb.append(playState);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        C597110NNi c597110NNi = this.e;
        C597110NNi c597110NNi2 = null;
        if (c597110NNi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentItem");
            c597110NNi = null;
        }
        Map<String, Object> map = c597110NNi.g;
        if (map != null) {
            map.put("display_state", Integer.valueOf(playState.getValue()));
            map.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        }
        C597870NQg c597870NQg = this.a;
        if (c597870NQg != null && (slcTemplateViewInfo = c597870NQg.LIZ) != null) {
            C597110NNi c597110NNi3 = this.e;
            if (c597110NNi3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentItem");
            } else {
                c597110NNi2 = c597110NNi3;
            }
            slcTemplateViewInfo.bindData(c597110NNi2.LIZ(), this.f);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        Object obj;
        SlcTemplateViewInfo slcTemplateViewInfo;
        Map map;
        SlcTemplateViewInfo slcTemplateViewInfo2;
        String strValueOf = null;
        if ((qModel instanceof C597110NNi) && qModel != null) {
            C597110NNi c597110NNi = (C597110NNi) qModel;
            this.e = c597110NNi;
            Map<String, Object> map2 = c597110NNi.g;
            if (map2 != null) {
                map2.put("index", Integer.valueOf(c597110NNi.j));
                map2.put("display_state", 0);
                map2.put("timestamp", Long.valueOf(System.currentTimeMillis()));
            }
            Map<String, ? extends Object> mapLIZ = c597110NNi.LIZ();
            C597870NQg c597870NQg = this.a;
            if (c597870NQg != null && (slcTemplateViewInfo2 = c597870NQg.LIZ) != null) {
                slcTemplateViewInfo2.setActionHandler((C601730Nc8) this.g.getValue());
            }
            Map map3 = (Map) CollectionsKt___CollectionsKt.firstOrNull((List) c597110NNi.a);
            if (map3 != null) {
                obj = map3.get("base_info");
            } else {
                obj = null;
            }
            if ((obj instanceof Map) && (map = (Map) obj) != null) {
                strValueOf = (String) map.get("product_id");
            }
            if (!(strValueOf instanceof String) || strValueOf == null) {
                strValueOf = String.valueOf(c597110NNi.a.hashCode());
            }
            this.f = strValueOf;
            C597870NQg c597870NQg2 = this.a;
            if (c597870NQg2 != null && (slcTemplateViewInfo = c597870NQg2.LIZ) != null) {
                slcTemplateViewInfo.bindData(mapLIZ, this.f);
            }
            this.c.a = this;
            this.j = false;
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ShopSliceCommonCardPresenter");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onBind: $");
            sb.append(this.f);
            sb.append(",time:");
            sb.append(System.currentTimeMillis());
            eCLoggerTag.d(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopSliceCommonCardPresenter(Fragment fragment, C597870NQg c597870NQg, ECStoreViewModel storeViewModel, C0NNC playProxy) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        Intrinsics.checkNotNullParameter(playProxy, "playProxy");
        this.a = c597870NQg;
        this.b = storeViewModel;
        this.c = playProxy;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(this, fragment, 103));
        this.f = "";
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(this, fragment, 102));
        this.i = 0.2f;
    }
}
