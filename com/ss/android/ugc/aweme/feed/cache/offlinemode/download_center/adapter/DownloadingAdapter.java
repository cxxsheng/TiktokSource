package com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.adapter;

import X.C05ZK;
import X.C0XNL;
import X.C13462058n;
import X.C1499705nE;
import X.C1500005nH;
import X.C1501005nR;
import X.C1510505oy;
import X.C2227308hI;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes23.dex */
public final class DownloadingAdapter extends BaseAdapter<Aweme> {
    public final Context x;
    public final Lazy y;

    public static final class DownloadingItemViewHolder extends C13462058n {
        public Aweme b;
        public int c;
        public final Lazy d;
        public final Lazy e;
        public final Lazy f;
        public final Lazy g;
        public final Lazy h;
        public final Lazy i;

        public final TextView h2() {
            return (TextView) this.f.getValue();
        }

        public final AppCompatSeekBar i2() {
            return (AppCompatSeekBar) this.d.getValue();
        }

        public final TextView j2() {
            return (TextView) this.g.getValue();
        }

        @Subscribe(threadMode = ThreadMode.MAIN)
        public final void onDownloadStateEvent(C1510505oy event) {
            String aid;
            Intrinsics.checkNotNullParameter(event, "event");
            String aid2 = event.LIZ.getAid();
            Aweme aweme = this.b;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid2, aid)) {
                int i = event.LIZIZ;
                this.c = i;
                k2(i);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DownloadingItemViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.c = 1;
            this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(itemView, ReportExperiment.MASK_REPORT));
            this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(itemView, 242));
            this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(itemView, 238));
            this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(itemView, 241));
            this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(itemView, 237));
            this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(itemView, 239));
        }

        public final void k2(int i) {
            switch (i) {
                case 1:
                    TextView textViewH2 = h2();
                    if (textViewH2 != null) {
                        textViewH2.setText("等待中");
                    }
                    TextView textViewJ2 = j2();
                    if (textViewJ2 != null) {
                        ViewExtensionsKt.makeGone(textViewJ2);
                    }
                    TextView textViewH22 = h2();
                    if (textViewH22 != null) {
                        textViewH22.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060198));
                        break;
                    }
                    break;
                case 2:
                    TextView textViewH23 = h2();
                    if (textViewH23 != null) {
                        textViewH23.setText("缓存中 · ");
                    }
                    TextView textViewJ22 = j2();
                    if (textViewJ22 != null) {
                        ViewExtensionsKt.LJIIIIZZ(textViewJ22);
                    }
                    TextView textViewH24 = h2();
                    if (textViewH24 != null) {
                        textViewH24.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060198));
                        break;
                    }
                    break;
                case 3:
                case 4:
                case 8:
                    TextView textViewH25 = h2();
                    if (textViewH25 != null) {
                        textViewH25.setText("已暂停");
                    }
                    TextView textViewJ23 = j2();
                    if (textViewJ23 != null) {
                        ViewExtensionsKt.makeGone(textViewJ23);
                    }
                    TextView textViewH26 = h2();
                    if (textViewH26 != null) {
                        textViewH26.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060156));
                        break;
                    }
                    break;
                case 6:
                    TextView textViewH27 = h2();
                    if (textViewH27 != null) {
                        textViewH27.setText("网络异常，已暂停");
                    }
                    TextView textViewJ24 = j2();
                    if (textViewJ24 != null) {
                        ViewExtensionsKt.makeGone(textViewJ24);
                    }
                    TextView textViewH28 = h2();
                    if (textViewH28 != null) {
                        textViewH28.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060156));
                        break;
                    }
                    break;
                case 7:
                    TextView textViewH29 = h2();
                    if (textViewH29 != null) {
                        textViewH29.setText("缓存失败，点击重试");
                    }
                    TextView textViewJ25 = j2();
                    if (textViewJ25 != null) {
                        ViewExtensionsKt.makeGone(textViewJ25);
                    }
                    TextView textViewH210 = h2();
                    if (textViewH210 != null) {
                        textViewH210.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060156));
                        break;
                    }
                    break;
            }
        }

        @Subscribe(threadMode = ThreadMode.MAIN)
        public final void onDownloadProgressEvent(C1499705nE event) {
            String aid;
            int i;
            Intrinsics.checkNotNullParameter(event, "event");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDownloadProgressEvent: aid = ");
            sb.append(event.LIZ);
            sb.append(", currentAid = ");
            Aweme aweme = this.b;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(", cacheSize = ");
            sb.append(event.LIZIZ);
            sb.append(", totalSize = ");
            sb.append(event.LIZJ);
            sb.append(", speed = ");
            sb.append(event.LIZLLL);
            StringBuilderCache.release(sb);
            String str = event.LIZ;
            Aweme aweme2 = this.b;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (Intrinsics.areEqual(str, aid2)) {
                View view = (View) this.e.getValue();
                if (view != null) {
                    ViewExtensionsKt.LJIIIIZZ(view);
                }
                TextView textView = (TextView) this.e.getValue();
                if (textView != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(C1500005nH.LIZ(event.LIZIZ));
                    sb2.append(" / ");
                    sb2.append(C1500005nH.LIZ(event.LIZJ));
                    textView.setText(StringBuilderCache.release(sb2));
                }
                AppCompatSeekBar appCompatSeekBarI2 = i2();
                if (appCompatSeekBarI2 != null) {
                    appCompatSeekBarI2.setMax(100);
                }
                long j = event.LIZIZ;
                long j2 = event.LIZJ;
                AppCompatSeekBar appCompatSeekBarI22 = i2();
                if (appCompatSeekBarI22 != null) {
                    if (j2 > 0) {
                        i = (int) (((j * 1.0d) / j2) * 100);
                    } else {
                        i = 0;
                    }
                    appCompatSeekBarI22.setProgress(i);
                }
                TextView textViewJ2 = j2();
                if (textViewJ2 != null) {
                    ViewExtensionsKt.LJIIIIZZ(textViewJ2);
                }
                TextView textViewJ22 = j2();
                if (textViewJ22 != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(C1500005nH.LIZ((long) event.LIZLLL));
                    sb3.append("/s");
                    textViewJ22.setText(StringBuilderCache.release(sb3));
                }
            }
        }

        public final void bind(final Aweme aweme) {
            int iIntValue;
            boolean z;
            String desc;
            Pair<Long, Long> pair;
            String nickname;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.itemView, new C05ZK(this));
            if (aweme == null) {
                return;
            }
            this.b = aweme;
            OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
            Integer numLJIILLIIL = OfflineActiveDownloadManager.LJIILLIIL(aweme.getAid());
            if (numLJIILLIIL != null) {
                iIntValue = numLJIILLIIL.intValue();
            } else {
                iIntValue = 4;
            }
            this.c = iIntValue;
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4d8_res_0x7f0ac551);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zkr);
            String desc2 = aweme.getDesc();
            int i = 0;
            if (desc2 != null && desc2.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            UrlModel cover = null;
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                User author = aweme.getAuthor();
                if (author != null) {
                    nickname = author.getNickname();
                } else {
                    nickname = null;
                }
                sb.append(nickname);
                sb.append("的视频");
                desc = StringBuilderCache.release(sb);
            } else {
                desc = aweme.getDesc();
            }
            textView.setText(desc);
            k2(this.c);
            AppCompatSeekBar appCompatSeekBarI2 = i2();
            if (appCompatSeekBarI2 != null) {
                appCompatSeekBarI2.setEnabled(false);
            }
            AppCompatSeekBar appCompatSeekBarI22 = i2();
            if (appCompatSeekBarI22 != null) {
                appCompatSeekBarI22.setThumb(null);
            }
            AppCompatSeekBar appCompatSeekBarI23 = i2();
            if (appCompatSeekBarI23 != null) {
                appCompatSeekBarI23.setMax(100);
            }
            String aid = aweme.getAid();
            if (aid != null && (pair = OfflineActiveDownloadManager.LJIILIIL.get(aid)) != null) {
                long jLongValue = pair.getFirst().longValue();
                long jLongValue2 = pair.getSecond().longValue();
                AppCompatSeekBar appCompatSeekBarI24 = i2();
                if (appCompatSeekBarI24 != null) {
                    if (jLongValue2 > 0) {
                        i = (int) (((jLongValue * 1.0d) / jLongValue2) * 100);
                    }
                    appCompatSeekBarI24.setProgress(i);
                }
                TextView textViewJ2 = j2();
                if (textViewJ2 != null) {
                    ViewExtensionsKt.LJIIIIZZ(textViewJ2);
                }
                View view = (View) this.e.getValue();
                if (view != null) {
                    ViewExtensionsKt.LJIIIIZZ(view);
                }
                TextView textView2 = (TextView) this.e.getValue();
                if (textView2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(C1500005nH.LIZ(jLongValue));
                    sb2.append(" / ");
                    sb2.append(C1500005nH.LIZ(jLongValue2));
                    textView2.setText(StringBuilderCache.release(sb2));
                }
            } else {
                AppCompatSeekBar appCompatSeekBarI25 = i2();
                if (appCompatSeekBarI25 != null) {
                    appCompatSeekBarI25.setProgress(0);
                }
                View view2 = (View) this.e.getValue();
                if (view2 != null) {
                    ViewExtensionsKt.makeGone(view2);
                }
                TextView textViewJ22 = j2();
                if (textViewJ22 != null) {
                    ViewExtensionsKt.makeGone(textViewJ22);
                }
            }
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            smartImageView.setCircleOptions(builderNewBuilder.build());
            Video video = aweme.getVideo();
            if (video != null) {
                cover = video.getCover();
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.LJIIZILJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060040));
            lightenImageRequestBuilderLoad.display();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.adapter.DownloadingAdapter$DownloadingItemViewHolder$bind$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, DownloadingAdapter$DownloadingItemViewHolder$bind$2.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(DownloadingAdapter$DownloadingItemViewHolder$bind$2 downloadingAdapter$DownloadingItemViewHolder$bind$2, View view3) {
                    NextLiveData<Integer> nextLiveData;
                    String simpleName;
                    NextLiveData<Integer> nextLiveData2;
                    int i2 = this.c;
                    if (i2 == 2) {
                        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{3, 7});
                        OfflineActiveDownloadManager offlineActiveDownloadManager2 = OfflineActiveDownloadManager.LIZ;
                        OfflineActiveDownloadManager.LJIL(aweme, listListOf);
                        C1501005nR c1501005nR = (C1501005nR) this.i.getValue();
                        if (c1501005nR != null && (nextLiveData2 = c1501005nR.a) != null) {
                            nextLiveData2.setValue(3);
                        }
                    } else if ((i2 == 1 || i2 == 3 || i2 == 6 || i2 == 7 || i2 == 4 || i2 == 8) && !NoDoubleClickUtils.isDoubleClick(view3)) {
                        Context context = this.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        if (NetworkUtils.LJ(context)) {
                            DownLoadUtils downLoadUtils = DownLoadUtils.LIZ;
                            List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(aweme);
                            downLoadUtils.getClass();
                            long jLJIIJJI = DownLoadUtils.LJIIJJI(listListOf2);
                            Context context2 = this.itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            DownLoadUtils.LJIIJ(downLoadUtils, context2, CollectionsKt__CollectionsJVMKt.listOf(aweme), jLJIIJJI, new ALambdaS527S0200000_2(aweme, this, 34));
                        } else {
                            OfflineActiveDownloadManager offlineActiveDownloadManager3 = OfflineActiveDownloadManager.LIZ;
                            OfflineActiveDownloadManager.LJJIJ(aweme);
                            C1501005nR c1501005nR2 = (C1501005nR) this.i.getValue();
                            if (c1501005nR2 != null && (nextLiveData = c1501005nR2.a) != null) {
                                nextLiveData.setValue(2);
                            }
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(System.currentTimeMillis());
                            sb3.append(",2,");
                            sb3.append(downloadingAdapter$DownloadingItemViewHolder$bind$2.toString());
                            sb3.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb3.append(simpleName);
                            sb3.append(',');
                            sb3.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb3.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.dow3.ada.DownloadingAdapter$DownloadingItemViewHolder$bind$2", "com_ss_android_ugc_aweme_feed_cache_offlinemode_download_center_adapter_DownloadingAdapter$DownloadingItemViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            View view3 = (View) this.h.getValue();
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 2052));
            }
        }
    }

    public DownloadingAdapter(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.x = context;
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 243));
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof DownloadingItemViewHolder) && EventBusWrapper.isRegistered(holder)) {
            EventBusWrapper.unregister(holder);
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        DownloadingItemViewHolder downloadingItemViewHolder;
        int iIntValue;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        String aid = null;
        if ((holder instanceof DownloadingItemViewHolder) && (downloadingItemViewHolder = (DownloadingItemViewHolder) holder) != null) {
            if (!EventBusWrapper.isRegistered(downloadingItemViewHolder)) {
                EventBusWrapper.register(downloadingItemViewHolder);
            }
            OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
            Aweme aweme = downloadingItemViewHolder.b;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            Integer numLJIILLIIL = OfflineActiveDownloadManager.LJIILLIIL(aid);
            if (numLJIILLIIL != null) {
                iIntValue = numLJIILLIIL.intValue();
            } else {
                iIntValue = 4;
            }
            downloadingItemViewHolder.c = iIntValue;
            downloadingItemViewHolder.k2(iIntValue);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        DownloadingItemViewHolder downloadingItemViewHolder;
        if ((viewHolder instanceof DownloadingItemViewHolder) && (downloadingItemViewHolder = (DownloadingItemViewHolder) viewHolder) != null) {
            downloadingItemViewHolder.bind((Aweme) this.mItems.get(i));
            downloadingItemViewHolder.a = new ACListenerS16S0200000_2(this, viewHolder, 495);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0967, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new DownloadingItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }
}
