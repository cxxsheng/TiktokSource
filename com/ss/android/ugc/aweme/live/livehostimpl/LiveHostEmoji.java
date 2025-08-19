package com.ss.android.ugc.aweme.live.livehostimpl;

import X.C1741480vJH;
import X.C2251291CxI;
import X.C410370FwG;
import X.InterfaceC1578390r4E;
import X.InterfaceC1741560vJP;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livehostapi.business.IHostEmoji;
import com.bytedance.android.livehostapi.business.IMiddleWareHostEmoji;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livehostapi.business.model.emoji.SelfEmoji;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.live.livehostimpl.LiveHostEmoji;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes44.dex */
public class LiveHostEmoji implements IHostEmoji {
    public static Pattern sEmojiPattern = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\[)([^\\[\\]]+)(])");
    public Map<String, InterfaceC1741560vJP> selfObservers = new HashMap();

    @Override // com.bytedance.android.livehostapi.business.IMiddleWareHostEmoji
    public List<BaseEmoji> loadAllBaseEmoji() {
        ISmallEmojiAdapter smartAdapter = EmojiServiceProxy.get().getSmartAdapter();
        return parseFromHost(smartAdapter.loadBaseEmoji(0, smartAdapter.getAllEmojiCount()));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostEmoji
    public void manageSelfEmoji(Context context) {
        if (context != null) {
            SmartRouter.buildRoute(context, "//emoji_manager").open();
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddleWareHostEmoji
    public Drawable getRealDrawable(String str) {
        return EmojiServiceProxy.get().getSmartAdapter().getRealDrawable(AppContextManager.INSTANCE.getApplicationContext(), str);
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddleWareHostEmoji
    public void unregisterSelfEmojiObserver(String str) {
        EmojiServiceProxy.get().LJIILLIIL();
        C1741480vJH.LIZ.LIZ(this.selfObservers.get(str));
        this.selfObservers.remove(str);
    }

    public static List<BaseEmoji> parseFromHost(List<com.ss.android.ugc.aweme.emoji.base.BaseEmoji> list) {
        ArrayList arrayList = new ArrayList();
        for (com.ss.android.ugc.aweme.emoji.base.BaseEmoji baseEmoji : list) {
            BaseEmoji baseEmoji2 = new BaseEmoji();
            baseEmoji2.setIconId(baseEmoji.LIZ);
            baseEmoji2.setLocalFilePath(baseEmoji.getLocalFilePath());
            baseEmoji2.setDescription(baseEmoji.getText());
            arrayList.add(baseEmoji2);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List<InterfaceC1578390r4E> parseSelfEmojiFromHost(List<Emoji> list) {
        List<String> list2;
        ArrayList arrayList = new ArrayList();
        if (!C410370FwG.LIZ(list)) {
            for (Emoji emoji : list) {
                String uri = null;
                if (emoji != null) {
                    SelfEmoji selfEmoji = new SelfEmoji();
                    selfEmoji.setId(String.valueOf(emoji.getId()));
                    selfEmoji.setAnimatedImage(C2251291CxI.LIZIZ(emoji.getAnimateUrl()));
                    selfEmoji.setStaticImage(C2251291CxI.LIZIZ(emoji.getStaticUrl()));
                    selfEmoji.setAnimateType(emoji.getAnimateType());
                    selfEmoji.setDisplayName(emoji.getDisplayName());
                    selfEmoji.setResourcesId(emoji.getResourcesId());
                    selfEmoji.setStickerType(emoji.getStickerType());
                    ImageModel animatedImage = selfEmoji.getAnimatedImage();
                    if (animatedImage != null) {
                        list2 = animatedImage.mUrls;
                    } else {
                        list2 = null;
                    }
                    selfEmoji.setUrls(list2);
                    selfEmoji.setGif(true);
                    ImageModel animatedImage2 = selfEmoji.getAnimatedImage();
                    if (animatedImage2 != null) {
                        uri = animatedImage2.getUri();
                    }
                    selfEmoji.setWebUri(uri);
                    uri = selfEmoji;
                }
                arrayList.add(uri);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostEmoji
    public void addSelfEmoji(Context context, SelfEmoji selfEmoji) {
        try {
            EmojiServiceProxy.get().LJIILLIIL();
            C1741480vJH.LIZ.LJFF(Long.parseLong(selfEmoji.getId()));
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv523", "asel2em", "java/lang/NumberFormatException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddleWareHostEmoji
    public void registerSelfEmojiObserver(final IMiddleWareHostEmoji.ISelfEmojiListener iSelfEmojiListener, String str) {
        InterfaceC1741560vJP interfaceC1741560vJP = new InterfaceC1741560vJP() { // from class: X.1DDp
            @Override // X.InterfaceC1741560vJP
            public final void C3(String str2, List list, boolean z) {
            }

            @Override // X.InterfaceC1741560vJP
            public final void LLZZ(String str2, List list, boolean z) {
            }

            @Override // X.InterfaceC1741560vJP
            public final void onGetSelfEmojis(List<Emoji> list) {
                iSelfEmojiListener.onGetSelfEmojis(LiveHostEmoji.parseSelfEmojiFromHost(list));
            }

            @Override // X.InterfaceC1741560vJP
            public final void r0(List<Emoji> list) {
                iSelfEmojiListener.onGetSelfEmojis(LiveHostEmoji.parseSelfEmojiFromHost(list));
            }

            @Override // X.InterfaceC1741560vJP
            public final void l(String str2, List list, boolean z) {
                iSelfEmojiListener.onDeleteSelfEmojis(LiveHostEmoji.parseSelfEmojiFromHost(list), z, str2);
            }

            @Override // X.InterfaceC1741560vJP
            public final void p(String str2, boolean z, List list, List list2) {
                iSelfEmojiListener.onAddSelfEmojis(LiveHostEmoji.parseSelfEmojiFromHost(list), z, str2);
            }

            @Override // X.InterfaceC1741560vJP
            public final void y3(List<Emoji> list, Emoji emoji, boolean z, String str2) {
                iSelfEmojiListener.onAddSelfEmojis(LiveHostEmoji.parseSelfEmojiFromHost(list), z, str2);
            }
        };
        if (this.selfObservers.containsKey(str)) {
            return;
        }
        this.selfObservers.put(str, interfaceC1741560vJP);
        EmojiServiceProxy.get().LJIILLIIL();
        C1741480vJH c1741480vJH = C1741480vJH.LIZ;
        c1741480vJH.LIZIZ(this.selfObservers.get(str));
        iSelfEmojiListener.onGetSelfEmojis(parseSelfEmojiFromHost(c1741480vJH.LJIIJ()));
        c1741480vJH.LJIJ();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostEmoji
    public void previewSelfEmoji(Context context, SelfEmoji selfEmoji) throws NumberFormatException {
        Emoji emoji;
        long j;
        if (context != null) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//gif_emoji");
            if (selfEmoji == null) {
                emoji = null;
            } else {
                emoji = new Emoji();
                String id = selfEmoji.getId();
                if (id != null) {
                    j = Long.parseLong(id);
                } else {
                    j = -1;
                }
                emoji.setId(j);
                emoji.setAnimateUrl(C2251291CxI.LIZ(selfEmoji));
                emoji.setStaticUrl(C2251291CxI.LIZ(selfEmoji));
                emoji.setAnimateType(selfEmoji.getAnimateType());
                emoji.setDisplayName(selfEmoji.getDisplayName());
                emoji.setResourcesId(selfEmoji.getResourcesId());
                emoji.setStickerType(selfEmoji.getStickerType());
            }
            smartRouteBuildRoute.withParam("gif_emoji", (Serializable) emoji);
            smartRouteBuildRoute.withParam("withZoomAnimation", true);
            smartRouteBuildRoute.withParam("enter_from", "ttlive_vs_comments");
            smartRouteBuildRoute.open();
        }
    }
}
