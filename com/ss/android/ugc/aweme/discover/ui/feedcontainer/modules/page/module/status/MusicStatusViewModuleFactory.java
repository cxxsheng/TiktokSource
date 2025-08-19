package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.status;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule;
import com.ss.android.ugc.aweme.search.mob.MusicSearchFeedbackClickMobEvent;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes12.dex */
public class MusicStatusViewModuleFactory implements IModule.IFactory {
    public static volatile MusicStatusViewModuleFactory LIZ;

    public static MusicStatusViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (MusicStatusViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new MusicStatusViewModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "music";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "status_view";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        final StatusViewConfig statusViewConfig;
        if (obj instanceof StatusViewConfig) {
            statusViewConfig = (StatusViewConfig) obj;
        } else {
            statusViewConfig = null;
        }
        return new StatusViewModule(statusViewConfig) { // from class: X.0ZAV
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule
            public final void Q0(C898510Z6o c898510Z6o, Map map) {
                List<FeedStructModel> flatList;
                C0ZAZ c0zaz;
                C0ZHL c0zhlB0;
                Context context;
                boolean z;
                reset();
                String cardId = null;
                if (c898510Z6o != null) {
                    flatList = c898510Z6o.getFlatList();
                } else {
                    flatList = null;
                }
                boolean z2 = false;
                if (flatList != null) {
                    if (flatList.isEmpty()) {
                        z = true;
                        if (flatList != null) {
                        }
                        if (!z && !z2) {
                            return;
                        }
                    } else {
                        z = false;
                    }
                    if (flatList.size() == 1) {
                        BusinessDataItem businessDataItem = flatList.get(0).getBusinessDataItem();
                        if (businessDataItem != null) {
                            cardId = businessDataItem.getCardId();
                        }
                        if (Intrinsics.areEqual(cardId, "douyin.search_music_filter_tab")) {
                            z2 = true;
                        }
                    }
                    if (!z) {
                        return;
                    }
                }
                KeyEvent.Callback statusView = M0().getStatusView(1);
                if ((statusView instanceof C0ZAZ) && (c0zaz = (C0ZAZ) statusView) != null && (c0zhlB0 = B0()) != null && (context = c0zhlB0.LIZ) != null) {
                    try {
                        c0zaz.setStatus(T0(context, c898510Z6o));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.sta12.MusicStatusViewModule", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    R0();
                    IMExtKt.LJIILL(M0(), (int) C850710XIs.LIZIZ(75));
                    InterfaceC891850Ys0<FeedModel> interfaceC891850Ys0L0 = L0();
                    if (interfaceC891850Ys0L0 != null) {
                        interfaceC891850Ys0L0.b(z2);
                    }
                    InterfaceC891850Ys0<FeedModel> interfaceC891850Ys0L02 = L0();
                    if (interfaceC891850Ys0L02 != null) {
                        interfaceC891850Ys0L02.LLLLLLL();
                    }
                }
            }

            /* JADX WARN: Type inference failed for: r1v6, types: [T, java.lang.Object, java.lang.String] */
            public final DmtDefaultStatus T0(Context context, final C898510Z6o c898510Z6o) {
                try {
                    C01Z8 c01z8 = C01Z8.LIZIZ;
                    Boolean showMusicFeedbackEntrance = c01z8.LIZ.getShowMusicFeedbackEntrance();
                    Intrinsics.checkNotNullExpressionValue(showMusicFeedbackEntrance, "getShowMusicFeedbackEntrance(...)");
                    if (!showMusicFeedbackEntrance.booleanValue()) {
                        return null;
                    }
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = "";
                    try {
                        ?? schema = c01z8.LIZ.getFeConfigCollection().getMusicFaq().getSchema();
                        Intrinsics.checkNotNullExpressionValue(schema, "getSchema(...)");
                        objectRef.element = schema;
                    } catch (NullValueException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.sta12.MusicStatusViewModule", "gempstafomu", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                    }
                    SpannableString spannableString = new SpannableString(context.getString(R.string.__res_0x7f117937));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0Z0L
                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                        public final void updateDrawState(TextPaint ds) {
                            Intrinsics.checkNotNullParameter(ds, "ds");
                            super.updateDrawState(ds);
                            ds.setUnderlineText(false);
                        }

                        @Override // android.text.style.ClickableSpan
                        public final void onClick(View textView) {
                            String asString;
                            JsonObject log;
                            JsonElement jsonElement;
                            String asString2;
                            JsonObject log2;
                            JsonElement jsonElement2;
                            Intrinsics.checkNotNullParameter(textView, "textView");
                            C029F c029fLIZ = C029G.LIZ(objectRef.element);
                            c029fLIZ.LIZ("enter_from", "music_search_result");
                            C0ZAV c0zav = this;
                            C898510Z6o c898510Z6o2 = c898510Z6o;
                            c0zav.getClass();
                            String str = "";
                            if (c898510Z6o2 == null || (log2 = c898510Z6o2.getLog()) == null || (jsonElement2 = log2.get("search_id")) == null || (asString = jsonElement2.getAsString()) == null) {
                                asString = "";
                            }
                            c029fLIZ.LIZ("search_id", asString);
                            C0ZAV c0zav2 = this;
                            C898510Z6o c898510Z6o3 = c898510Z6o;
                            c0zav2.getClass();
                            if (c898510Z6o3 != null && (log = c898510Z6o3.getLog()) != null && (jsonElement = log.get("search_keyword")) != null && (asString2 = jsonElement.getAsString()) != null) {
                                str = asString2;
                            }
                            c029fLIZ.LIZ("search_keyword", str);
                            C2249061Cth.LIZLLL();
                            C2249061Cth.LJFF.LJIIIZ(c029fLIZ.LIZIZ().toString());
                            MusicSearchFeedbackClickMobEvent musicSearchFeedbackClickMobEvent = new MusicSearchFeedbackClickMobEvent();
                            musicSearchFeedbackClickMobEvent.LJJIJIIJI("music_search_result");
                            musicSearchFeedbackClickMobEvent.post();
                        }
                    }, 8, spannableString.length(), 33);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0600fd)), 8, spannableString.length(), 33);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198)), 0, 9, 33);
                    DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
                    builder.LIZLLL(R.drawable.__res_0x7f0840c0);
                    builder.LIZ.LJIILLIIL = true;
                    builder.title(R.string.__res_0x7f11b499);
                    builder.LIZIZ(spannableString);
                    return builder.build();
                } catch (NullValueException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.sta12.MusicStatusViewModule", "gempstafomu", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                    DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(context);
                    builder2.LIZLLL(R.drawable.__res_0x7f0840c0);
                    builder2.title(R.string.__res_0x7f11b499);
                    builder2.desc(R.string.__res_0x7f11b49a);
                    return builder2.build();
                }
            }
        };
    }
}
