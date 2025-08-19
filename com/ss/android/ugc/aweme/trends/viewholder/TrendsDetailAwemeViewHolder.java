package com.ss.android.ugc.aweme.trends.viewholder;

import X.AbstractC1077990e38;
import X.AbstractC1335090kjo;
import X.C1073000dv5;
import X.C1075010dyK;
import X.C10K4;
import X.C1501905na;
import X.C21629519e6;
import X.C2227308hI;
import X.C836250WkW;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.utils.AwemeMaterialUtil;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobAwemeShowInfo;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobItem;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobItemSubscriptInfo;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.services.performance.IAVPerformance;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.sticker.data.FlashMobAwemeLabel;
import com.ss.android.ugc.aweme.trends.ab.TrendsPageDiggCountExperiment;
import com.ss.android.ugc.aweme.trends.model.TrendsDetailAwemeModel;
import com.ss.android.ugc.aweme.trends.network.TrendsDetail;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailAwemeViewModel;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailViewModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.TrendsInfo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class TrendsDetailAwemeViewHolder extends TrendsDetailBaseViewHolder<TrendsDetailAwemeModel> {
    public final SmartImageView i;
    public final SmartImageView j;
    public final DmtTextView k;
    public final OwnerViewModelLazy l;

    /* renamed from: m, reason: collision with root package name */
    public final OwnerViewModelLazy f13653m;
    public long n;
    public UrlModel o;
    public final TrendsDetailAwemeViewHolder$listener$1 p;

    public final TrendsDetailViewModel l2() {
        return (TrendsDetailViewModel) this.f13653m.getValue();
    }

    @Override // com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailBaseViewHolder, X.AbstractC1078560e43
    public final void onUnbind() {
        super.onUnbind();
        this.n = -1L;
        this.o = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailBaseViewHolder, X.AbstractC1078560e43
    public final void i2() {
        Aweme aweme;
        String aid;
        Object objValueOf;
        String strLJI;
        String aid2;
        String str;
        boolean z;
        String icon;
        int iLIZIZ;
        int iLIZIZ2;
        UrlModel cover;
        super.i2();
        final TrendsDetailAwemeModel trendsDetailAwemeModel = (TrendsDetailAwemeModel) this.g;
        if (trendsDetailAwemeModel != null) {
            final FlashMobItem flashMobItem = trendsDetailAwemeModel.LIZ;
            final int i = this.f;
            SmartImageView smartImageView = this.i;
            if (smartImageView != null) {
                smartImageView.setContentDescription(this.itemView.getContext().getString(R.string.__res_0x7f11b6e4, Integer.valueOf(i + 1)));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new View.OnClickListener() { // from class: X.0kjh
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1335020kjh.class.getName());
                            LIZ(this, view);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:99:0x0362  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public static void LIZ(X.ViewOnClickListenerC1335020kjh r19, android.view.View r20) {
                        /*
                            Method dump skipped, instructions count: 962
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1335020kjh.LIZ(X.0kjh, android.view.View):void");
                    }
                });
            }
            if (flashMobItem.getAweme() != null) {
                z = true;
            } else {
                z = false;
            }
            int i2 = 8;
            if (z) {
                Aweme aweme2 = flashMobItem.getAweme();
                if (aweme2 != null) {
                    Video video = aweme2.getVideo();
                    if (video != null) {
                        cover = video.getCover();
                    } else {
                        cover = null;
                    }
                    p2(cover);
                    if (aweme2.isMeteor()) {
                        SmartImageView smartImageView2 = this.j;
                        if (smartImageView2 != null) {
                            smartImageView2.setVisibility(0);
                            smartImageView2.setImageResource(R.drawable.__res_0x7f081728);
                        }
                    } else if (C21629519e6.LJJJIL(aweme2)) {
                        SmartImageView smartImageView3 = this.j;
                        if (smartImageView3 != null) {
                            if (PhotosService.LIZIZ.LJJIJL(smartImageView3, aweme2)) {
                                i2 = 0;
                            }
                            smartImageView3.setVisibility(i2);
                        }
                    } else if (C21629519e6.LJJIJIL(aweme2) && !C21629519e6.LJIILL(aweme2)) {
                        SmartImageView smartImageView4 = this.j;
                        if (smartImageView4 != null) {
                            smartImageView4.setVisibility(0);
                            PhotosService.LIZIZ.LJJJ().setLivePhotoIcon(smartImageView4, aweme2);
                        }
                    } else if (C1073000dv5.LIZJ(aweme2)) {
                        SmartImageView smartImageView5 = this.j;
                        if (smartImageView5 != null) {
                            smartImageView5.setVisibility(0);
                            smartImageView5.setImageResource(R.drawable.__res_0x7f08172d);
                        }
                    } else {
                        SmartImageView smartImageView6 = this.j;
                        if (smartImageView6 != null) {
                            smartImageView6.setVisibility(8);
                        }
                    }
                    o2(aweme2.getFlashMobLabel());
                }
            } else {
                FlashMobAwemeShowInfo showInfo = flashMobItem.getShowInfo();
                if (showInfo != null) {
                    String cover2 = showInfo.getCover();
                    if (cover2 != null) {
                        UrlModel urlModel = new UrlModel();
                        urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(cover2));
                        p2(urlModel);
                    }
                    FlashMobItemSubscriptInfo subscriptInfo = showInfo.getSubscriptInfo();
                    if (subscriptInfo != null) {
                        icon = subscriptInfo.getIcon();
                    } else {
                        icon = null;
                    }
                    FlashMobItemSubscriptInfo subscriptInfo2 = showInfo.getSubscriptInfo();
                    if (subscriptInfo2 != null) {
                        iLIZIZ = C1501905na.LIZIZ(subscriptInfo2.getHeight());
                    } else {
                        iLIZIZ = 0;
                    }
                    FlashMobItemSubscriptInfo subscriptInfo3 = showInfo.getSubscriptInfo();
                    if (subscriptInfo3 != null) {
                        iLIZIZ2 = C1501905na.LIZIZ(subscriptInfo3.getWidth());
                    } else {
                        iLIZIZ2 = 0;
                    }
                    if (StringExtKt.isNotNullOrEmpty(icon) && iLIZIZ > 0 && iLIZIZ2 > 0) {
                        SmartImageView smartImageView7 = this.j;
                        if (smartImageView7 != null) {
                            IMExtKt.setHeight(smartImageView7, iLIZIZ);
                            IndicatorExternalsKt.LIZ(smartImageView7, iLIZIZ2);
                            smartImageView7.setVisibility(0);
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) icon);
                            lightenImageRequestBuilderLoad.into(smartImageView7);
                            lightenImageRequestBuilderLoad.display();
                        }
                    } else {
                        SmartImageView smartImageView8 = this.j;
                        if (smartImageView8 != null) {
                            smartImageView8.setVisibility(8);
                        }
                    }
                    o2(showInfo.getLabelInfo());
                }
            }
        }
        TrendsDetailAwemeModel trendsDetailAwemeModel2 = (TrendsDetailAwemeModel) this.g;
        if (trendsDetailAwemeModel2 != null && (aweme = trendsDetailAwemeModel2.LIZ.getAweme()) != null && (aid = aweme.getAid()) != null && !((TrendsDetailAwemeViewModel) this.l.getValue()).c.contains(aid)) {
            Lazy lazy = TrendsDetailMobUtils.LIZ;
            TrendsDetailActivityPageData pageData = (TrendsDetailActivityPageData) this.c.LIZ;
            int i3 = this.f;
            Intrinsics.checkNotNullParameter(pageData, "pageData");
            Aweme aweme3 = trendsDetailAwemeModel2.LIZ.getAweme();
            if (aweme3 != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "single_song");
                eventMapBuilderNewBuilder.appendParam("from_group_id", pageData.getAwemeId());
                String aid3 = aweme3.getAid();
                String str2 = "";
                if (aid3 == null) {
                    aid3 = "";
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid3);
                String authorUid = aweme3.getAuthorUid();
                if (authorUid == null) {
                    authorUid = "";
                }
                eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                Music music = aweme3.getMusic();
                if (music == null) {
                    objValueOf = "";
                } else {
                    objValueOf = Long.valueOf(music.getId());
                }
                String strLJI2 = "music_id";
                eventMapBuilderNewBuilder.appendParam("music_id", objValueOf);
                TrendsInfo trendsInfo = pageData.getTrendsInfo();
                if (trendsInfo == null) {
                    strLJI = "music_id";
                } else {
                    strLJI = TrendsDetailMobUtils.LJI(trendsInfo);
                }
                eventMapBuilderNewBuilder.appendParam("item_trends_type", strLJI);
                eventMapBuilderNewBuilder.appendParam("is_trends_page", ProfileManager.VERSION);
                Map<String, String> mobParam = pageData.getMobParam();
                if (mobParam != null && (str = mobParam.get("enter_method")) != null) {
                    str2 = str;
                }
                eventMapBuilderNewBuilder.appendParam("enter_method", str2);
                TrendsInfo trendsInfo2 = pageData.getTrendsInfo();
                if (trendsInfo2 != null) {
                    strLJI2 = TrendsDetailMobUtils.LJI(trendsInfo2);
                }
                eventMapBuilderNewBuilder.appendParam("trends_type", strLJI2);
                Lazy lazy2 = AwemeMaterialUtil.LIZ;
                eventMapBuilderNewBuilder.appendParam("item_sucai_type", AwemeMaterialUtil.LIZIZ(pageData.getAweme()));
                CommonUtilsKt.LIZIZ(eventMapBuilderNewBuilder, (JSONObject) trendsDetailAwemeModel2.LIZJ.getValue());
                IAVMobService iAVMobServiceLIZIZ = TrendsDetailMobUtils.LIZIZ();
                if (iAVMobServiceLIZIZ != null) {
                    iAVMobServiceLIZIZ.onEventV3("detail_page_client_show", eventMapBuilderNewBuilder.builder());
                }
                ArrayList arrayList = (ArrayList) TrendsDetailMobUtils.LIZIZ;
                if ((!arrayList.isEmpty()) && (aid2 = aweme3.getAid()) != null) {
                    int size = arrayList.size() - 1;
                    List<List<String>> list = TrendsDetailMobUtils.LIZJ;
                    if (CollectionsKt___CollectionsKt.getOrNull(list, size) == null) {
                        ((ArrayList) list).add(new ArrayList());
                    }
                    List list2 = (List) CollectionsKt___CollectionsKt.getOrNull(list, size);
                    if (list2 != null && StringsKt__StringsKt.contains$default((CharSequence) aid2, (CharSequence) aid2, false, 2, (Object) null)) {
                        list2.add(aid2);
                        arrayList.set(size, Integer.valueOf(((Number) arrayList.get(size)).intValue() + 1));
                    }
                }
            }
            TrendsDetailMobUtils.LJIILLIIL("trends_page_client_show", pageData, trendsDetailAwemeModel2, i3);
            ((TrendsDetailAwemeViewModel) this.l.getValue()).c.add(aid);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailBaseViewHolder
    public final void k2(List<AbstractC1077990e38<TrendsDetailAwemeModel>> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (TrendsPageDiggCountExperiment.LIZ()) {
            final TrendsDetailActivityPageData trendsDetailActivityPageData = (TrendsDetailActivityPageData) this.c.LIZ;
            list.add(new AbstractC1335090kjo<TrendsDetailAwemeModel>(this, trendsDetailActivityPageData) { // from class: X.0kjO
                public View h;
                public TextView i;

                @Override // X.AbstractC1077990e38
                public final boolean LJJIIJ() {
                    return true;
                }

                @Override // X.AbstractC1077990e38
                public final void LJJIIZ() {
                    this.h = LJJIII(R.id.b8_);
                    this.i = (TextView) LJJIII(R.id.ono);
                }

                @Override // X.AbstractC1077990e38
                public final void LJJIIJZLJL() {
                    long diggCount;
                    Aweme aweme = LJJI().LIZ.getAweme();
                    if (aweme != null) {
                        TextView textView = this.i;
                        if (textView != null) {
                            AwemeStatistics statistics = aweme.getStatistics();
                            if (statistics != null) {
                                diggCount = statistics.getDiggCount();
                            } else {
                                diggCount = 0;
                            }
                            textView.setText(C1HGN.LIZ(diggCount));
                            Drawable drawable = ContextCompat.getDrawable(textView.getContext(), R.drawable.__res_0x7f08172c);
                            if (drawable != null) {
                                float f = 16;
                                drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                textView.setCompoundDrawables(drawable, null, null, null);
                            }
                            textView.setVisibility(0);
                        }
                        View view = this.h;
                        if (view != null) {
                            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1275068416, 0}));
                            view.setVisibility(0);
                        }
                    }
                }

                @Subscribe
                public final void onVideoEvent(C21629419e5 event) {
                    String aid;
                    TextView textView;
                    long diggCount;
                    AwemeStatistics statistics;
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event.LIZ == 13 && (event.LIZIZ instanceof String)) {
                        Aweme aweme = LJJI().LIZ.getAweme();
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        if (Intrinsics.areEqual(aid, event.LIZIZ) && (textView = this.i) != null) {
                            Aweme aweme2 = LJJI().LIZ.getAweme();
                            if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
                                diggCount = statistics.getDiggCount();
                            } else {
                                diggCount = 0;
                            }
                            textView.setText(C1HGN.LIZ(diggCount));
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this, trendsDetailActivityPageData);
                    Intrinsics.checkNotNullParameter(this, "owner");
                    Intrinsics.checkNotNullParameter(trendsDetailActivityPageData, "pageData");
                }
            });
        }
    }

    public final void p2(UrlModel urlModel) {
        this.o = urlModel;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        Intrinsics.checkNotNullExpressionValue(lightenImageRequestBuilderLoad, "load(...)");
        int[] iArrLIZ = C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
        if (iArrLIZ != null) {
            lightenImageRequestBuilderLoad.LIZLLL(iArrLIZ);
        }
        this.n = -1L;
        lightenImageRequestBuilderLoad.into(this.i);
        lightenImageRequestBuilderLoad.callerId("TrendsDetailAwemeViewHolder");
        lightenImageRequestBuilderLoad.display(this.p);
    }

    public final void o2(FlashMobAwemeLabel flashMobAwemeLabel) {
        ShapeDrawable shapeDrawableLIZ;
        if (flashMobAwemeLabel == null) {
            DmtTextView dmtTextView = this.k;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
                return;
            }
            return;
        }
        String labelText = flashMobAwemeLabel.getLabelText();
        String labelTextColor = flashMobAwemeLabel.getLabelTextColor();
        String backgroundColor = flashMobAwemeLabel.getBackgroundColor();
        if (StringExtKt.isNotNullOrEmpty(labelText) && StringExtKt.isNotNullOrEmpty(labelTextColor) && StringExtKt.isNotNullOrEmpty(backgroundColor)) {
            DmtTextView dmtTextView2 = this.k;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
                dmtTextView2.setText(labelText);
                try {
                    dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(labelTextColor));
                    shapeDrawableLIZ = C836250WkW.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backgroundColor), C1501905na.LIZIZ(4));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.vie.tre14", "seleftoplab", "java/lang/Exception", ProfileManager.VERSION);
                    dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                    shapeDrawableLIZ = C836250WkW.LIZ(-1, C1501905na.LIZIZ(4));
                }
                dmtTextView2.setBackground(shapeDrawableLIZ);
                return;
            }
            return;
        }
        DmtTextView dmtTextView3 = this.k;
        if (dmtTextView3 != null) {
            dmtTextView3.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m2(kotlin.jvm.functions.Function1<? super X.C1334710kjC, kotlin.Unit> r6) {
        /*
            r5 = this;
            long r3 = r5.n
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L81
            X.0kjC r2 = new X.0kjC
            r2.<init>()
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r0 = r5.n
            long r3 = r3 - r0
            r2.LJFF = r3
            X.0kfF r4 = new X.0kfF
            r4.<init>()
            int r0 = r5.f
            r4.LIZ = r0
            RealItem r0 = r5.g
            com.ss.android.ugc.aweme.trends.model.TrendsDetailAwemeModel r0 = (com.ss.android.ugc.aweme.trends.model.TrendsDetailAwemeModel) r0
            if (r0 == 0) goto L3b
            com.ss.android.ugc.aweme.flashmob.detail.FlashMobItem r1 = r0.LIZ
            if (r1 == 0) goto L3b
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.getAweme()
            if (r0 == 0) goto L82
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.getAweme()
            if (r0 == 0) goto L8d
            java.lang.String r0 = r0.getAid()
        L39:
            r4.LJ = r0
        L3b:
            com.ss.android.ugc.aweme.base.model.UrlModel r3 = r5.o
            if (r3 == 0) goto L63
            java.lang.Integer r1 = r3.getWidth()
            java.lang.String r0 = "getWidth(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r1.intValue()
            r4.LIZIZ = r0
            java.lang.Integer r1 = r3.getHeight()
            java.lang.String r0 = "getHeight(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r1.intValue()
            r4.LIZJ = r0
            java.lang.String r0 = r3.getUri()
            r4.LIZLLL = r0
        L63:
            r2.LJII = r4
            r6.invoke(r2)
            X.0dyK<PageData> r0 = r5.c
            PageData r0 = r0.LIZ
            com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData r0 = (com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData) r0
            java.lang.Integer r0 = r0.getActivityId()
            X.0kjt r1 = X.C1332420kfV.LIZIZ(r0)
            if (r1 == 0) goto L7d
            com.ss.android.ugc.aweme.utils.StepMobType r0 = com.ss.android.ugc.aweme.utils.StepMobType.COVER
            r1.LIZ(r0, r2)
        L7d:
            r0 = -1
            r5.n = r0
        L81:
            return
        L82:
            com.ss.android.ugc.aweme.flashmob.detail.FlashMobAwemeShowInfo r0 = r1.getShowInfo()
            if (r0 == 0) goto L8d
            java.lang.String r0 = r0.getShowId()
            goto L39
        L8d:
            r0 = 0
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailAwemeViewHolder.m2(kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v18, types: [com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailAwemeViewHolder$listener$1] */
    public TrendsDetailAwemeViewHolder(View itemView, C1075010dyK<TrendsDetailActivityPageData> vhContext) {
        super(itemView, vhContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.i = (SmartImageView) h2(R.id.cover);
        this.j = (SmartImageView) h2(R.id.lkw);
        this.k = (DmtTextView) h2(R.id.xkx);
        this.l = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(TrendsDetailAwemeViewModel.class), new ALambdaS859S0100000_28(this, 1003), null);
        this.f13653m = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(TrendsDetailViewModel.class), new ALambdaS859S0100000_28(this, 1004), null);
        this.n = -1L;
        this.p = new ImageDisplayListener() { // from class: com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailAwemeViewHolder$listener$1
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageFailed(Uri uri, Throwable throwable) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onRelease(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.LIZIZ.n = SystemClock.elapsedRealtime();
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.LIZIZ.m2(new ALambdaS912S0100000_28(th, 630));
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                IAVMonitorService iAVMonitorServiceMonitorService;
                IAVPerformance iAVPerformanceProvideAVPerformance;
                TrendsInfo trendsInfo;
                List<TrendsInfo> trendsInfos;
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.LIZIZ.m2(AFLambdaS386S0000000_28.get$arr$(213));
                if (!this.LIZIZ.l2().j) {
                    this.LIZIZ.l2().j = true;
                    if (this.LIZIZ.l2().l) {
                        IExternalService orNull = IExternalService.Companion.getOrNull();
                        if (orNull != null && (iAVMonitorServiceMonitorService = orNull.monitorService()) != null && (iAVPerformanceProvideAVPerformance = iAVMonitorServiceMonitorService.provideAVPerformance()) != null) {
                            Lazy lazy = TrendsDetailMobUtils.LIZ;
                            TrendsDetail value = this.LIZIZ.l2().b.getValue();
                            if (value != null && (trendsInfos = value.getTrendsInfos()) != null) {
                                trendsInfo = (TrendsInfo) CollectionsKt___CollectionsKt.firstOrNull((List) trendsInfos);
                            } else {
                                trendsInfo = null;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            if (trendsInfo != null) {
                                linkedHashMap.put("trends_id", String.valueOf(trendsInfo.id));
                                linkedHashMap.put("trends_type", TrendsDetailMobUtils.LJI(trendsInfo));
                                String str = trendsInfo.flashMobTitle;
                                String str2 = "";
                                if (str == null) {
                                    str = "";
                                }
                                linkedHashMap.put("flash_mob_title", str);
                                String str3 = trendsInfo.flashMobId;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                linkedHashMap.put("flash_mob_id", str3);
                                String str4 = trendsInfo.title;
                                if (str4 == null) {
                                    str4 = "";
                                }
                                linkedHashMap.put("trends_name", str4);
                                String strValueOf = String.valueOf(trendsInfo.ugId);
                                if (strValueOf == null) {
                                    strValueOf = "";
                                }
                                linkedHashMap.put("ugid", strValueOf);
                                String strValueOf2 = String.valueOf(trendsInfo.musicId);
                                if (strValueOf2 != null) {
                                    str2 = strValueOf2;
                                }
                                linkedHashMap.put("music_id", str2);
                            }
                            iAVPerformanceProvideAVPerformance.end("trends_detail_page", "first_cover_render", linkedHashMap);
                            return;
                        }
                        return;
                    }
                    this.LIZIZ.l2().k = true;
                }
            }
        };
    }
}
