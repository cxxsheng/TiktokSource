package com.ss.android.ugc.aweme.base.module.player.speedplay;

import X.C0Y1R;
import X.C0Y4Z;
import X.C0YWY;
import X.C1660070tBy;
import X.C21629519e6;
import X.C447701hw;
import X.C860820Xj3;
import X.C860830Xj4;
import X.C860990XjK;
import X.C861140XjZ;
import X.C863580XnV;
import X.C865370XqO;
import X.C865830Xr8;
import X.C868020Xuf;
import X.C868090Xum;
import X.C871860Y2b;
import X.C871920Y2h;
import X.C872240Y3n;
import X.InterfaceC860180Xi1;
import X.InterfaceC860190Xi2;
import X.InterfaceC860870Xj8;
import Y.AObjectS159S0100000_21;
import Y.ATListenerS449S0200000_21;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayer;
import com.ss.android.ugc.aweme.base.vm.SearchCardClickArea;
import com.ss.android.ugc.aweme.discover.helper.DoubleSpeedPlaybackHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSlidesPhotosAlbum;
import com.ss.android.ugc.aweme.discover.widget.LongPressLayoutForSlidesPhotos;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class SearchDoubleSpeedPlayBackPresenter extends SearchBasePresenter implements WeakHandler.IHandler, InterfaceC860870Xj8 {
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 116));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 115));
    public final AObjectS159S0100000_21 k = new AObjectS159S0100000_21(this, 109);
    public final AObjectS159S0100000_21 l = new AObjectS159S0100000_21(this, 108);

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS159S0100000_21 f8649m = new AObjectS159S0100000_21(this, 110);
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 117));
    public LongPressLayout o;

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void a0() {
        QmiHandler.removeMessages2((Handler) this.j.getValue(), 49);
    }

    public final View c0() {
        return (View) this.n.getValue();
    }

    public final boolean d0() {
        C865830Xr8 c865830Xr8;
        C863580XnV c863580XnV;
        C860820Xj3 c860820Xj3;
        C860830Xj4 c860830Xj4;
        SearchCardParams searchCardParams = this.h;
        boolean z = false;
        if (searchCardParams != null && (c865830Xr8 = searchCardParams.b) != null && (c863580XnV = c865830Xr8.LIZ) != null && (c860820Xj3 = c863580XnV.LJII) != null && (c860830Xj4 = c860820Xj3.LIZ) != null && c860830Xj4.LIZ == 1) {
            z = true;
        }
        return !z;
    }

    public final boolean e0() {
        boolean z;
        C865830Xr8 c865830Xr8;
        C863580XnV c863580XnV;
        C860820Xj3 c860820Xj3;
        C860830Xj4 c860830Xj4;
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (c865830Xr8 = searchCardParams.b) != null && (c863580XnV = c865830Xr8.LIZ) != null && (c860820Xj3 = c863580XnV.LJII) != null && (c860830Xj4 = c860820Xj3.LIZ) != null && c860830Xj4.LIZIZ == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        if (!d0() || !z2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void X() {
        QLiveData<C860990XjK> qLiveData;
        QLiveData<C860990XjK> qLiveData2;
        QLiveData<C860990XjK> qLiveData3;
        QLiveData<SearchCardClickArea> qLiveData4;
        super.X();
        C861140XjZ c861140XjZ = (C861140XjZ) this.i.getValue();
        if (c861140XjZ != null && (qLiveData4 = c861140XjZ.k) != null) {
            qLiveData4.observe(getQContext().lifecycleOwner(), this.k);
        }
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData3 = c865370XqOU.h) != null) {
            qLiveData3.observe(getQContext().lifecycleOwner(), this.l);
        }
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData2 = c865370XqOU2.i) != null) {
            qLiveData2.observe(getQContext().lifecycleOwner(), this.f8649m);
        }
        C865370XqO c865370XqOU3 = U();
        if (c865370XqOU3 != null && (qLiveData = c865370XqOU3.e) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.f8649m);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        LongPressLayout longPressLayout;
        Intrinsics.checkNotNullParameter(model, "model");
        this.o = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p23);
        if (C447701hw.LIZ() && (longPressLayout = this.o) != null) {
            longPressLayout.setBackgroundResource(R.drawable.__res_0x7f08545b);
        }
        LongPressLayout longPressLayout2 = this.o;
        if (longPressLayout2 != null) {
            longPressLayout2.setOnUpListener(new ATListenerS449S0200000_21(model, this, 0));
        }
        ((Set) model.f8616O.getValue()).add(this);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Aweme aweme;
        String aid;
        SearchCardParams searchCardParams;
        ViewGroup viewGroupLIZIZ;
        if (message != null && message.what == 49) {
            Object obj = message.obj;
            String strLIZLLL = null;
            if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null) {
                String aid2 = aweme.getAid();
                Aweme aweme2 = getAweme();
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid2, aid) && !aweme.isAd() && C0Y4Z.LJFF(aweme) == 0) {
                    if ((!(!SearchIterationCodeSettings.LIZIZ("bin_search_iaa_show_hint")) || Intrinsics.areEqual(C868020Xuf.LIZIZ(-1L, aweme), C868090Xum.LIZ)) && e0() && (searchCardParams = this.h) != null) {
                        Aweme aweme3 = searchCardParams.f8617m;
                        ItemMobParam itemMobParamLIZJ = searchCardParams.LIZJ();
                        if (aweme3 != null && itemMobParamLIZJ != null) {
                            if (C21629519e6.LJJJIL(aweme3)) {
                                strLIZLLL = SearchCardMobHelper.LIZLLL(aweme3);
                            }
                            C871920Y2h c871920Y2hLIZ = C0Y1R.LIZ(aweme3, itemMobParamLIZJ, itemMobParamLIZJ.LJJZ, strLIZLLL);
                            if (e0() && (viewGroupLIZIZ = DoubleSpeedPlaybackHelper.LIZIZ(aweme3, c871920Y2hLIZ, c0(), this.o)) != null) {
                                final WeakReference weakReference = new WeakReference(viewGroupLIZIZ);
                                TimonTransmit.android_view_View_postDelayed(viewGroupLIZIZ, new Runnable() { // from class: X.03iO
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        View view = weakReference.get();
                                        if (view != null) {
                                            view.setVisibility(8);
                                        }
                                    }
                                }, PageSessionHandleDelay.DEFAULT);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC860870Xj8
    public final boolean C(float f, float f2) {
        C0YWY c0ywy;
        Integer num;
        Aweme aweme;
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbumInvoke;
        C1660070tBy c1660070tByInvoke;
        ItemMobParam itemMobParam;
        Function0<C1660070tBy> function0;
        Function0<SearchSlidesPhotosAlbum> function02;
        SearchVideoPlayer searchVideoPlayerZk1 = C872240Y3n.LIZ(getQContext().activity()).Zk1(getQContext().getUiManager());
        String strLIZLLL = null;
        if (searchVideoPlayerZk1 != null && (c0ywy = searchVideoPlayerZk1.LJI) != null && c0ywy.LJI != null && c0ywy.LJI.isPlaying()) {
            Aweme aweme2 = getAweme();
            if (aweme2 != null && aweme2.isAwemeFromXiGua()) {
                num = 24;
            } else if (C21629519e6.LJJJIL(getAweme())) {
                num = 17;
            } else if (!C21629519e6.LJJJIL(getAweme())) {
                num = 16;
            } else {
                num = null;
            }
            SearchCardParams searchCardParams = this.h;
            if (searchCardParams != null) {
                aweme = searchCardParams.f8617m;
            } else {
                aweme = null;
            }
            final LongPressLayout longPressLayout = this.o;
            if (searchCardParams != null && (function02 = searchCardParams.L) != null) {
                searchSlidesPhotosAlbumInvoke = function02.invoke();
            } else {
                searchSlidesPhotosAlbumInvoke = null;
            }
            SearchCardParams searchCardParams2 = this.h;
            if (searchCardParams2 != null && (function0 = searchCardParams2.M) != null) {
                c1660070tByInvoke = function0.invoke();
            } else {
                c1660070tByInvoke = null;
            }
            SearchCardParams searchCardParams3 = this.h;
            if (searchCardParams3 == null || (itemMobParam = searchCardParams3.LIZJ()) == null) {
                ItemMobParam.LJLIL.getClass();
                itemMobParam = new ItemMobParam();
            }
            if (C21629519e6.LJJJIL(aweme)) {
                strLIZLLL = SearchCardMobHelper.LIZLLL(aweme);
            }
            if (aweme != null && longPressLayout != null && num != null && d0()) {
                Aweme aweme3 = aweme;
                if (DoubleSpeedPlaybackHelper.LJIIIIZZ(f, f2, c0ywy, searchSlidesPhotosAlbumInvoke, c1660070tByInvoke, aweme, C0Y1R.LIZ(aweme, itemMobParam, itemMobParam.LJJZ, strLIZLLL), longPressLayout, c0(), num.intValue(), new InterfaceC860180Xi1() { // from class: X.0Xhv
                    @Override // X.InterfaceC860180Xi1
                    public final void LIZ(boolean z) {
                        LongPressLayoutForSlidesPhotos longPressLayoutForSlidesPhotos;
                        QLiveData<Boolean> qLiveData;
                        LongPressLayout longPressLayout2 = longPressLayout;
                        Boolean boolValueOf = null;
                        if (longPressLayout2 instanceof LongPressLayoutForSlidesPhotos) {
                            longPressLayoutForSlidesPhotos = (LongPressLayoutForSlidesPhotos) longPressLayout2;
                            if (longPressLayoutForSlidesPhotos != null) {
                                longPressLayoutForSlidesPhotos.setDispatchTouchEventToTargetView(!z);
                            }
                        } else {
                            longPressLayoutForSlidesPhotos = null;
                        }
                        if (z && longPressLayoutForSlidesPhotos != null) {
                            longPressLayoutForSlidesPhotos.LIZIZ();
                        }
                        C865370XqO c865370XqOU = this.U();
                        if (c865370XqOU != null && (qLiveData = c865370XqOU.f2462J) != null) {
                            qLiveData.postValue(Boolean.valueOf(z));
                        }
                        this.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[speedOn] dispatchTouchEventToTargetView:");
                        if (longPressLayoutForSlidesPhotos != null) {
                            boolValueOf = Boolean.valueOf(longPressLayoutForSlidesPhotos.getDispatchTouchEventToTargetView());
                        }
                        sb.append(boolValueOf);
                        StringBuilderCache.release(sb);
                    }
                }) || C871860Y2b.LIZJ(f, f2, c0ywy, aweme3, C0Y1R.LIZ(aweme, itemMobParam, itemMobParam.LJJZ, strLIZLLL), longPressLayout, c0(), num.intValue(), new InterfaceC860190Xi2() { // from class: X.0Xhu
                    @Override // X.InterfaceC860190Xi2
                    public final void LIZ(boolean z) {
                        LongPressLayoutForSlidesPhotos longPressLayoutForSlidesPhotos;
                        LongPressLayout longPressLayout2 = this.LIZ.o;
                        Boolean boolValueOf = null;
                        if (longPressLayout2 instanceof LongPressLayoutForSlidesPhotos) {
                            longPressLayoutForSlidesPhotos = (LongPressLayoutForSlidesPhotos) longPressLayout2;
                            if (longPressLayoutForSlidesPhotos != null) {
                                longPressLayoutForSlidesPhotos.setDispatchTouchEventToTargetView(!z);
                            }
                        } else {
                            longPressLayoutForSlidesPhotos = null;
                        }
                        if (z && longPressLayoutForSlidesPhotos != null) {
                            longPressLayoutForSlidesPhotos.LIZIZ();
                        }
                        this.LIZ.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[speedOn] dispatchTouchEventToTargetView:");
                        if (longPressLayoutForSlidesPhotos != null) {
                            boolValueOf = Boolean.valueOf(longPressLayoutForSlidesPhotos.getDispatchTouchEventToTargetView());
                        }
                        sb.append(boolValueOf);
                        StringBuilderCache.release(sb);
                    }
                })) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
