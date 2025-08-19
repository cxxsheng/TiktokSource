package com.ss.android.ugc.aweme.musiccard.listenlater.feedbottombtn;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.TriggerStrategy;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.view.FeedBottomBtnTemplateView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.music.card.MusicCardKeva;
import com.ss.android.ugc.aweme.feed.plato.business.music.card.MusicCardListenLaterFrequencyControl;
import com.ss.android.ugc.aweme.feed.plato.business.music.card.viewHolder.MusicCardConfig;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes12.dex */
public final class MusicCardListenLaterFeedBottomBtnFactory implements IFeedBottomBtnFactory {
    public static volatile MusicCardListenLaterFeedBottomBtnFactory LIZIZ;

    public static MusicCardListenLaterFeedBottomBtnFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (MusicCardListenLaterFeedBottomBtnFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MusicCardListenLaterFeedBottomBtnFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final List<String> createQIMustId() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final boolean shouldCreateModule(FeedParam feedParams) {
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnBizModule createModule() {
        return new IFeedBottomBtnBizModule() { // from class: X.14Eh
            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final List<String> LIZ(QModel qModel) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final IFeedBottomBtnPresenter createPresenter(IFeedBottomBtnAbility ability) {
                Intrinsics.checkNotNullParameter(ability, "ability");
                return new FeedBottomBtnTemplatePresenter(ability) { // from class: X.14Eg
                    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
                    public final void LJJJJ() {
                        super.LJJJJ();
                        EventBusWrapper.unregister(this);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
                    public final void LJJJJLL() {
                        super.LJJJJLL();
                        Lazy lazy = MusicCardListenLaterFrequencyControl.LIZ;
                        Lazy lazy2 = MusicCardKeva.LIZ;
                        MusicCardKeva.LIZJ(Integer.valueOf(((Number) MusicCardKeva.LIZIZ("listen_later_show_not_click_count", 0)).intValue() + 1), "listen_later_show_not_click_count");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
                    public final void LJJJJJL(QModel qModel) {
                        super.LJJJJJL(qModel);
                        EventBusWrapper.register(this);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(ability);
                        Intrinsics.checkNotNullParameter(ability, "ability");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
                    public final void LJJJZ(TriggerStrategy triggerStrategy) {
                        String aid;
                        Intrinsics.checkNotNullParameter(triggerStrategy, "triggerStrategy");
                        Aweme aweme = LJJIZ().getAweme();
                        if (aweme != null && (aid = aweme.getAid()) != null) {
                            Lazy lazy = MusicCardListenLaterFrequencyControl.LIZ;
                            if (!((CopyOnWriteArraySet) MusicCardListenLaterFrequencyControl.LIZ.getValue()).contains(aid)) {
                                super.LJJJZ(triggerStrategy);
                            }
                        }
                    }

                    @Subscribe
                    public final void updateButton(C2079307yW event) {
                        String aid;
                        Intrinsics.checkNotNullParameter(event, "event");
                        String str = event.LIZ;
                        if (StringsKt__StringsKt.isBlank(str)) {
                            return;
                        }
                        Aweme aweme = LJJIZ().getAweme();
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        if (Intrinsics.areEqual(str, aid) && Intrinsics.areEqual(event.LIZIZ, Boolean.TRUE)) {
                            this.q.LIZIZ();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
                    public final void LJJJJLI(View view, C20273214Ed config) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(config, "config");
                        super.LJJJJLI(view, config);
                        Lazy lazy = MusicCardListenLaterFrequencyControl.LIZ;
                        Lazy lazy2 = MusicCardKeva.LIZ;
                        MusicCardKeva.LIZJ(0L, "listen_later_next_show_timestamp");
                        MusicCardKeva.LIZJ(0L, "listen_later_last_record_timestamp");
                        MusicCardKeva.LIZJ(0, "listen_later_show_not_click_count");
                    }
                };
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final View createView(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new FeedBottomBtnTemplateView(context);
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final boolean LIZIZ(VideoItemParams videoItemParams, String btnName) {
                String aid;
                int iIntValue;
                Intrinsics.checkNotNullParameter(btnName, "btnName");
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                Aweme aweme = videoItemParams.getAweme();
                if (aweme != null && aweme.getAwemeType() == 155 && (aid = videoItemParams.getAweme().getAid()) != null) {
                    Lazy lazy = MusicCardListenLaterFrequencyControl.LIZ;
                    if (!((CopyOnWriteArraySet) MusicCardListenLaterFrequencyControl.LIZ.getValue()).contains(aid)) {
                        long jLIZ = C1114080ezL.LIZ();
                        Lazy lazy2 = MusicCardKeva.LIZ;
                        if (jLIZ - ((Number) MusicCardKeva.LIZIZ("listen_later_next_show_timestamp", 0L)).longValue() > 0) {
                            if (((Number) MusicCardKeva.LIZIZ("listen_later_last_record_timestamp", 0L)).longValue() == 0) {
                                MusicCardKeva.LIZJ(Long.valueOf(jLIZ), "listen_later_last_record_timestamp");
                                return true;
                            }
                            long jLongValue = jLIZ - ((Number) MusicCardKeva.LIZIZ("listen_later_last_record_timestamp", 0L)).longValue();
                            Lazy lazy3 = MusicCardConfig.LIZIZ;
                            float f = 24;
                            float f2 = 3600000;
                            if (jLongValue > ((long) (MusicCardConfig.LIZIZ(JsonObjectExtensionKt.LJFF((JsonObject) lazy3.getValue(), "listen_later_notice_show_record_duration")) * f * f2))) {
                                MusicCardKeva.LIZJ(Long.valueOf(jLIZ), "listen_later_last_record_timestamp");
                                MusicCardKeva.LIZJ(0, "listen_later_show_not_click_count");
                                return true;
                            }
                            int iIntValue2 = ((Number) MusicCardKeva.LIZIZ("listen_later_show_not_click_count", 0)).intValue();
                            Integer numLJII = JsonObjectExtensionKt.LJII((JsonObject) lazy3.getValue(), "listen_later_notice_show_not_click_count");
                            if (numLJII != null) {
                                iIntValue = numLJII.intValue();
                            } else {
                                iIntValue = 2;
                            }
                            if (iIntValue2 < iIntValue) {
                                return true;
                            }
                            MusicCardKeva.LIZJ(Long.valueOf(jLIZ + ((long) (MusicCardConfig.LIZIZ(JsonObjectExtensionKt.LJFF((JsonObject) lazy3.getValue(), "listen_later_notice_show_time_off")) * f * f2))), "listen_later_next_show_timestamp");
                            MusicCardKeva.LIZJ(0L, "listen_later_last_record_timestamp");
                            MusicCardKeva.LIZJ(0, "listen_later_show_not_click_count");
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnProtocol getProtocol() {
        return new IFeedBottomBtnProtocol() { // from class: X.02w1
            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
            public final String getName() {
                return "feed_music_card_listen_later_btn";
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
            public final String getGroup() {
                return IFeedBottomBtnProtocol.DefaultImpls.getGroup(this);
            }
        };
    }
}
