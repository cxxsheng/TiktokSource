package com.ss.android.ugc.aweme.modules.videoInfo.meta.adapter;

import X.AnonymousClass0920;
import X.AnonymousClass0921;
import X.AnonymousClass0922;
import X.AnonymousClass0929;
import X.AnonymousClass0944;
import X.C08F8;
import X.C092D;
import X.C092U;
import X.C092V;
import X.C092Y;
import X.C0XNL;
import X.C1686330tsK;
import X.C1695730u7U;
import X.C18DW;
import X.C1DW4;
import X.C2314008vH;
import X.C2379609Dz;
import X.C300640Bjf;
import X.InterfaceC23483091y;
import Y.AObjectS118S0300000_4;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longervideo.IXiGuaGuideService;
import com.ss.android.ugc.aweme.longervideo.landscape.download.XiGuaGuideService;
import com.ss.android.ugc.aweme.mob.VideoLvShowEvent;
import com.ss.android.ugc.aweme.modules.videoInfo.meta.adapter.LongVideoEpisodeAdapter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.vm.LongVideoViewModel;
import com.ss.android.ugc.aweme.vm.RelatedVideoViewModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.XiguaGuide;
import com.ss.ugc.aweme.XiguaGuidePopup;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class LongVideoEpisodeAdapter extends RecyclerView.Adapter<C092U> {
    public final FragmentActivity a;
    public final AlbumInfoStruct b;
    public final List<AnonymousClass0929> c;
    public final RelatedVideoViewModel d;
    public final Lazy e;
    public C1686330tsK f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.c.get(i).LIZ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        C092U holder = (C092U) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.onUnbind();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        final C092U c092v;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
                        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
                        c092v = new C092U(0, layoutInflaterFrom, parent);
                    } else {
                        String strLJFF = C2314008vH.LJFF(this.b);
                        LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(parent.getContext());
                        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom2, "from(...)");
                        c092v = new C092Y(strLJFF, layoutInflaterFrom2, parent, R.layout.__res_0x7f0d2c95);
                    }
                } else {
                    LayoutInflater layoutInflaterFrom3 = LayoutInflater.from(parent.getContext());
                    Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom3, "from(...)");
                    c092v = new C092V(layoutInflaterFrom3, R.layout.__res_0x7f0d2c96, parent, false);
                }
            } else {
                String strLJFF2 = C2314008vH.LJFF(this.b);
                LayoutInflater layoutInflaterFrom4 = LayoutInflater.from(parent.getContext());
                Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom4, "from(...)");
                c092v = new C092Y(strLJFF2, layoutInflaterFrom4, parent, R.layout.__res_0x7f0d2c8f);
            }
        } else {
            LayoutInflater layoutInflaterFrom5 = LayoutInflater.from(parent.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom5, "from(...)");
            c092v = new C092V(layoutInflaterFrom5, R.layout.__res_0x7f0d2c93, parent, false);
        }
        c092v.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener(c092v, c092v) { // from class: X.092B
            public final AObjectS118S0300000_4 a;

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                LongVideoEpisodeAdapter longVideoEpisodeAdapter = this.b;
                longVideoEpisodeAdapter.d.d.observe(longVideoEpisodeAdapter.a, this.a);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.b.d.d.removeObserver(this.a);
            }

            {
                this.a = new AObjectS118S0300000_4(this.b, c092v, c092v, 4);
            }
        });
        return c092v;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        String str2;
        LogPbBean logPbBean;
        String str3;
        String str4;
        Integer numValueOf;
        long j;
        String strLJIIZILJ;
        String str5;
        Integer numValueOf2;
        String str6;
        Aweme aweme;
        int i2;
        Aweme aweme2;
        Aweme aweme3;
        Aweme aweme4;
        Aweme aweme5;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        final C092U holder = (C092U) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int i3 = 0;
        if (C1DW4.LIZIZ.LIZIZ() && i == 0) {
            View view = holder.itemView;
            view.setPadding(view.getPaddingLeft(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view.getPaddingRight(), view.getPaddingBottom());
        }
        AnonymousClass0929 anonymousClass0929 = this.c.get(AnonymousClass0920.LIZ(holder));
        C1686330tsK value = this.d.d.getValue();
        Aweme aweme6 = null;
        if (value != null && (aweme5 = value.a) != null && (lVideoBriefStruct = aweme5.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
            str = episodeInfoStructNew.episodeId;
        } else {
            str = null;
        }
        EpisodeInfoStructNew episodeInfoStructNew2 = anonymousClass0929.LIZIZ;
        if (episodeInfoStructNew2 != null) {
            str2 = episodeInfoStructNew2.episodeId;
        } else {
            str2 = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(str, str2);
        if (holder.b != zAreEqual) {
            holder.i2(zAreEqual);
            holder.b = zAreEqual;
        }
        AnonymousClass0920.LIZ(holder);
        getItemCount();
        holder.h2(anonymousClass0929, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.modules.videoInfo.meta.adapter.LongVideoEpisodeAdapter.onBindViewHolder.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass2.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass2 anonymousClass2, View view2) {
                final String str7;
                final String str8;
                XiguaGuide xiguaGuide;
                XiguaGuide xiguaGuide2;
                Aweme aweme7;
                Aweme aweme8;
                String str9;
                String str10;
                IXiGuaGuideService iXiGuaGuideServiceLIZIZ;
                XiguaGuidePopup xiguaGuidePopup;
                Aweme aweme9;
                LongVideoEpisodeAdapter longVideoEpisodeAdapter = LongVideoEpisodeAdapter.this;
                longVideoEpisodeAdapter.f = longVideoEpisodeAdapter.d.d.getValue();
                final EpisodeInfoStructNew episodeInfoStructNew3 = LongVideoEpisodeAdapter.this.c.get(AnonymousClass0920.LIZ(holder)).LIZIZ;
                String simpleName = null;
                if (episodeInfoStructNew3 != null) {
                    str7 = episodeInfoStructNew3.episodeId;
                } else {
                    str7 = null;
                }
                final LongVideoEpisodeAdapter longVideoEpisodeAdapter2 = LongVideoEpisodeAdapter.this;
                AlbumInfoStruct albumInfoStruct = longVideoEpisodeAdapter2.b;
                if (albumInfoStruct != null && (str8 = albumInfoStruct.albumId) != null) {
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.modules.videoInfo.meta.adapter.LongVideoEpisodeAdapter$onBindViewHolder$2$1$1$requestNext$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            ((QLiveData) ((LongVideoViewModel) longVideoEpisodeAdapter2.e.getValue()).a.getValue()).postValue(new AnonymousClass0922(str8, "change_episode"));
                            return Unit.INSTANCE;
                        }
                    };
                    if (episodeInfoStructNew3 != null && (xiguaGuide = episodeInfoStructNew3.xiguaGuide) != null && xiguaGuide.guide && (xiguaGuide2 = episodeInfoStructNew3.xiguaGuide) != null && xiguaGuide2.guidePopup != null) {
                        longVideoEpisodeAdapter2.d.h.postValue(0);
                        C1686330tsK c1686330tsK = longVideoEpisodeAdapter2.f;
                        if (c1686330tsK == null || (aweme9 = c1686330tsK.a) == null || (aweme7 = aweme9.m838clone()) == null) {
                            aweme7 = new Aweme();
                        }
                        aweme7.setAid(episodeInfoStructNew3.awemeId);
                        LVideoBriefStruct lVideoBriefStruct2 = new LVideoBriefStruct();
                        lVideoBriefStruct2.episodeInfo = episodeInfoStructNew3;
                        lVideoBriefStruct2.albumInfo = longVideoEpisodeAdapter2.b;
                        aweme7.lvideoBrief = lVideoBriefStruct2;
                        ALambdaS227S0300000_4 aLambdaS227S0300000_4 = new ALambdaS227S0300000_4(episodeInfoStructNew3, (EpisodeInfoStructNew) function0, (Function0<Unit>) longVideoEpisodeAdapter2, (LongVideoEpisodeAdapter) 32);
                        C1686330tsK c1686330tsK2 = longVideoEpisodeAdapter2.f;
                        if (c1686330tsK2 != null) {
                            aweme8 = c1686330tsK2.a;
                        } else {
                            aweme8 = null;
                        }
                        XiguaGuide xiguaGuide3 = episodeInfoStructNew3.xiguaGuide;
                        if (xiguaGuide3 != null && (xiguaGuidePopup = xiguaGuide3.guidePopup) != null) {
                            str9 = xiguaGuidePopup.jumpConfirmTitle;
                        } else {
                            str9 = null;
                        }
                        C18DW c18dw = new C18DW(aweme7, aLambdaS227S0300000_4, aweme8, str9, 2);
                        FragmentActivity fragmentActivity = longVideoEpisodeAdapter2.a;
                        C1686330tsK c1686330tsK3 = longVideoEpisodeAdapter2.f;
                        if (c1686330tsK3 == null || (str10 = c1686330tsK3.d) == null) {
                            str10 = "";
                        }
                        AnonymousClass0921 anonymousClass0921 = new AnonymousClass0921(fragmentActivity, str10, "select_click", "select_click", false);
                        IXiGuaGuideService.LIZ.getClass();
                        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXiGuaGuideService.class, false);
                        if (serviceFromMap != null) {
                            iXiGuaGuideServiceLIZIZ = (IXiGuaGuideService) serviceFromMap;
                        } else {
                            iXiGuaGuideServiceLIZIZ = XiGuaGuideService.LIZIZ();
                        }
                        Intrinsics.checkNotNullExpressionValue(iXiGuaGuideServiceLIZIZ, "getService(...)");
                        InterfaceC23483091y interfaceC23483091yLIZ = iXiGuaGuideServiceLIZIZ.LIZ(anonymousClass0921);
                        if (interfaceC23483091yLIZ != null) {
                            interfaceC23483091yLIZ.LIZ(c18dw);
                        } else {
                            function0.invoke();
                        }
                    } else {
                        function0.invoke();
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mod1.vid27.met3.ada.LongVideoEpisodeAdapter$onBindViewHolder$2", "com_ss_android_ugc_aweme_modules_videoInfo_meta_adapter_LongVideoEpisodeAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        if (!anonymousClass0929.LIZJ) {
            anonymousClass0929.LIZJ = true;
            Context context = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            RelatedVideoViewModel relatedVideoViewModelLIZIZ = C092D.LIZIZ(C300640Bjf.LIZ(context));
            VideoLvShowEvent videoLvShowEvent = new VideoLvShowEvent();
            AnonymousClass0944 value2 = ((LongVideoViewModel) this.e.getValue()).b.getValue();
            if (value2 != null) {
                logPbBean = value2.d;
            } else {
                logPbBean = null;
            }
            String json = GsonUtil.toJson(logPbBean);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            videoLvShowEvent.LJJIIZI(json);
            C1686330tsK value3 = this.d.d.getValue();
            String strLJJI = "";
            if (value3 == null || (str3 = value3.d) == null) {
                str3 = "";
            }
            videoLvShowEvent.LJJIFFI(str3);
            C1686330tsK value4 = this.d.d.getValue();
            if (value4 == null || (str4 = value4.c) == null) {
                str4 = "";
            }
            videoLvShowEvent.LJJIJ(str4);
            C1686330tsK value5 = this.d.d.getValue();
            if (value5 != null && (aweme4 = value5.a) != null) {
                strLJJI = C1695730u7U.LJJI(aweme4);
            }
            videoLvShowEvent.LJJIIJ(strLJJI);
            C1686330tsK value6 = this.d.d.getValue();
            if (value6 != null && (aweme3 = value6.a) != null) {
                numValueOf = Integer.valueOf(C1695730u7U.LJJIFFI(aweme3));
            } else {
                numValueOf = null;
            }
            videoLvShowEvent.LJJIIJZLJL(numValueOf);
            EpisodeInfoStructNew episodeInfoStructNew3 = anonymousClass0929.LIZIZ;
            if (episodeInfoStructNew3 != null) {
                j = episodeInfoStructNew3.episodeType;
            } else {
                j = -1;
            }
            videoLvShowEvent.LJJIII(Long.valueOf(j));
            C1686330tsK value7 = this.d.d.getValue();
            if (value7 != null && (aweme2 = value7.a) != null) {
                strLJIIZILJ = C1695730u7U.LJIIZILJ(aweme2);
            } else {
                strLJIIZILJ = null;
            }
            videoLvShowEvent.LJIJJLI(strLJIIZILJ);
            EpisodeInfoStructNew episodeInfoStructNew4 = anonymousClass0929.LIZIZ;
            if (episodeInfoStructNew4 != null) {
                str5 = episodeInfoStructNew4.episodeId;
            } else {
                str5 = null;
            }
            videoLvShowEvent.LJJII(str5);
            C1686330tsK value8 = this.d.d.getValue();
            if (value8 != null) {
                Aweme aweme7 = value8.a;
                if (aweme7 != null && aweme7.isCopyRightLongVideo()) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                numValueOf2 = Integer.valueOf(1 ^ i2);
            } else {
                numValueOf2 = null;
            }
            videoLvShowEvent.LJJIIZ(numValueOf2);
            videoLvShowEvent.LJJI("选集");
            EpisodeInfoStructNew episodeInfoStructNew5 = anonymousClass0929.LIZIZ;
            if (episodeInfoStructNew5 != null) {
                i3 = episodeInfoStructNew5.cornerMark;
            }
            String status = "0";
            if (i3 != 3) {
                str6 = "0";
            } else {
                str6 = ProfileManager.VERSION;
            }
            videoLvShowEvent.LJIL("payment_type", str6);
            Intrinsics.checkNotNull(videoLvShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
            relatedVideoViewModelLIZIZ.getClass();
            videoLvShowEvent.LJIL("activity_id", null);
            Intrinsics.checkNotNull(videoLvShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
            videoLvShowEvent.LJIL("show_type", "number");
            C1686330tsK value9 = this.d.d.getValue();
            if (value9 != null && (aweme = value9.a) != null) {
                status = C1695730u7U.LJIIJ(aweme);
            }
            Intrinsics.checkNotNullParameter(status, "status");
            videoLvShowEvent.LJIL("lv_payment_status", status);
            C1686330tsK value10 = this.d.d.getValue();
            if (value10 != null) {
                aweme6 = value10.a;
            }
            String type = C2379609Dz.LIZJ(aweme6);
            Intrinsics.checkNotNullParameter(type, "type");
            videoLvShowEvent.LJIL("free_type", type);
            C08F8.LIZ(videoLvShowEvent, itemView);
            videoLvShowEvent.post();
        }
    }

    public LongVideoEpisodeAdapter(FragmentActivity activity, AlbumInfoStruct albumInfoStruct, List<AnonymousClass0929> contentData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        this.a = activity;
        this.b = albumInfoStruct;
        this.c = contentData;
        this.d = C092D.LIZIZ(activity);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 584));
    }
}
