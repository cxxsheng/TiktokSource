package com.ss.android.ugc.aweme.search.dynamic.ability.mix;

import X.AbstractC892640YtH;
import X.C013R;
import X.C0IPP;
import X.C0YE9;
import X.C1074360dxH;
import X.C1074380dxJ;
import X.C1340520ksZ;
import X.C889300Ynt;
import X.C889660YoT;
import X.C889670YoU;
import X.C889680YoV;
import X.C890450Ypk;
import X.C893560Yul;
import X.C893960YvP;
import X.InterfaceC889820Yoj;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.ui.background.MixSearchChangeColorManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.ui.h;
import com.ss.android.ugc.aweme.search.bytesync.BytesyncStreamDataManager;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.SearchAbilityDispatcher;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class MixSupportAbility extends AbstractC892640YtH {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 959));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 962));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 548));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 960));

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "MixSupportAbility";
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILIIL() {
        super.LJIILIIL();
        EventBusWrapper.unregister(this);
    }

    public final ItemMobParam LJIILL() {
        Object objLIZJ;
        AbsSearchViewHolder absSearchViewHolder;
        InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
        if (interfaceC889820YojLJIIJ != null) {
            objLIZJ = interfaceC889820YojLJIIJ.LIZJ();
        } else {
            objLIZJ = null;
        }
        if (!(objLIZJ instanceof C893560Yul) || (absSearchViewHolder = (AbsSearchViewHolder) objLIZJ) == null) {
            return null;
        }
        return absSearchViewHolder.LJJJIL();
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJII() {
        DynamicCardData dynamicCardData;
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null && (dynamicCardData = (DynamicCardData) C889670YoU.LIZ(c893960YvP)) != null && dynamicCardData.getWithByteSync()) {
            TransmitHandler transmitHandler = BytesyncStreamDataManager.LIZ;
            BytesyncStreamDataManager.LIZ((C889300Ynt) this.f.getValue());
            BytesyncStreamDataManager.LIZ.post(C0IPP.a);
        } else {
            TransmitHandler transmitHandler2 = BytesyncStreamDataManager.LIZ;
            BytesyncStreamDataManager.LIZIZ((C889300Ynt) this.f.getValue());
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        MixSearchChangeColorManager mixSearchChangeColorManager = (MixSearchChangeColorManager) this.d.getValue();
        if (mixSearchChangeColorManager != null) {
            mixSearchChangeColorManager.LJIIL = true;
            mixSearchChangeColorManager.LIZLLL(true);
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewDetachedFromWindow(View v) {
        String str;
        Intrinsics.checkNotNullParameter(v, "v");
        MixSearchChangeColorManager mixSearchChangeColorManager = (MixSearchChangeColorManager) this.d.getValue();
        if (mixSearchChangeColorManager != null) {
            ItemMobParam itemMobParamLJIILL = LJIILL();
            String str2 = null;
            if (itemMobParamLJIILL != null) {
                str = itemMobParamLJIILL.LJFF;
            } else {
                str = null;
            }
            ItemMobParam itemMobParamLJIILL2 = LJIILL();
            if (itemMobParamLJIILL2 != null) {
                str2 = itemMobParamLJIILL2.LJFF;
            }
            mixSearchChangeColorManager.LIZJ(!TextUtils.equals(str, str2));
        }
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILJJIL(SearchAbilityDispatcher owner) {
        final DynamicCardContext dynamicCardContextLJIIJJI;
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.LJIILJJIL(owner);
        EventBusWrapper.register(this);
        if (C013R.LIZ && (dynamicCardContextLJIIJJI = LJIIJJI()) != null) {
            C1074360dxH c1074360dxH = new C1074360dxH("general_search", 9);
            c1074360dxH.bindModel(new C1074380dxJ());
            c1074360dxH.LJJ(new h() { // from class: X.0YoM
                @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
                public final void oZ(Exception exc, Aweme aweme) {
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
                public final void onItemDiggSuccess(Pair<String, Integer> pair) {
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
                public final void setPresenter(C1074340dxF c1074340dxF) {
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
                public final Context getContext() {
                    return dynamicCardContextLJIIJJI.a;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
                public final boolean isViewValid() {
                    Fragment fragment = dynamicCardContextLJIIJJI.c.c.LJIIIZ;
                    if (fragment == null || !fragment.isVisible()) {
                        return false;
                    }
                    return true;
                }
            });
            if (LJIIJ() != null) {
                InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
                Intrinsics.checkNotNull(interfaceC889820YojLJIIJ);
                Object objLIZJ = interfaceC889820YojLJIIJ.LIZJ();
                Intrinsics.checkNotNull(objLIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.dynamic.business.vh.GenericDynamicCard");
                ((AbsSearchViewHolder) objLIZJ).q2(c1074360dxH);
                return;
            }
            "Required value was null.".toString();
            throw new IllegalStateException("Required value was null.");
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void openXigua(C0YE9 event) {
        SearchDynamicPatch searchDynamicPatchLIZIZ;
        List<Aweme> awemeList;
        Object next;
        DynamicCardContext dynamicCardContextLJIIJJI;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        C893960YvP c893960YvP = this.b;
        Context context = null;
        if (c893960YvP != null && (searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(c893960YvP)) != null && (awemeList = searchDynamicPatchLIZIZ.getAwemeList()) != null) {
            Iterator<T> it = awemeList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((Aweme) next).getAid(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Aweme aweme = (Aweme) next;
            if (aweme != null && (dynamicCardContextLJIIJJI = LJIIJJI()) != null && event.LIZIZ == dynamicCardContextLJIIJJI.LIZLLL() && TextUtils.equals(event.LIZ, aweme.getAid())) {
                DynamicCardContext dynamicCardContextLJIIJJI2 = LJIIJJI();
                if (dynamicCardContextLJIIJJI2 != null) {
                    context = dynamicCardContextLJIIJJI2.a;
                }
                Intrinsics.checkNotNull(context);
                C1340520ksZ.LIZ(context, aweme);
            }
        }
    }

    @Subscribe
    public final void onSearchCardStatusEvent(C889680YoV event) throws JSONException {
        DynamicCardData dynamicCardDataLIZ;
        SearchDynamicPatch searchDynamicPatchLIZIZ;
        List<Aweme> awemeList;
        List<Aweme> awemeList2;
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        C893960YvP c893960YvP = this.b;
        String alaSrc = null;
        if (c893960YvP != null && (searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(c893960YvP)) != null && (awemeList = searchDynamicPatchLIZIZ.getAwemeList()) != null && !awemeList.isEmpty()) {
            if (searchDynamicPatchLIZIZ != null && (awemeList2 = searchDynamicPatchLIZIZ.getAwemeList()) != null) {
                for (Aweme aweme : awemeList2) {
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(aid, event.LIZ)) {
                        String str = event.LIZ;
                        String str2 = event.LIZIZ;
                        String str3 = event.LIZJ;
                        JSONObject jSONObject = event.LIZLLL;
                        InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
                        if (interfaceC889820YojLJIIJ != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("aweme_id", str);
                            jSONObject2.put("action", str2);
                            jSONObject2.put("source", str3);
                            jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject);
                            interfaceC889820YojLJIIJ.sendEvent("searchCardStatusChange", jSONObject2);
                        }
                    }
                }
                return;
            }
            return;
        }
        C890450Ypk c890450Ypk = C890450Ypk.LIZ;
        C893960YvP c893960YvP2 = this.b;
        if (c893960YvP2 != null && (dynamicCardDataLIZ = C889660YoT.LIZ(c893960YvP2)) != null) {
            alaSrc = dynamicCardDataLIZ.getAlaSrc();
        }
        c890450Ypk.onSearchCardStatusEvent(alaSrc, event, LJIIJ());
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0193 A[ADDED_TO_REGION] */
    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C893960YvP r19) {
        /*
            Method dump skipped, instructions count: 704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.dynamic.ability.mix.MixSupportAbility.LJ(X.0YvP):void");
    }
}
