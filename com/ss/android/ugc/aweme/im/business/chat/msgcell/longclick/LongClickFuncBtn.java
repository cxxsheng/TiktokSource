package com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick;

import X.AbstractC1707130uPs;
import X.C0MZQ;
import X.C1706420uOj;
import X.C1709650uTw;
import X.C1709660uTx;
import X.C1709740uU5;
import X.C1709750uU6;
import X.C1709760uU7;
import X.C1709770uU8;
import X.C1709850uUG;
import X.C1709880uUJ;
import X.C1712280uYB;
import X.C408040FsV;
import X.InterfaceC1709500uTh;
import X.InterfaceC1709710uU2;
import Y.AConsumerS121S0100000_34;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.bd.im.model.group.collect.CollectState;
import com.bd.im.model.group.sharedalbum.AlbumState;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.abtest.ABIMLongPressPanelOpt;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPublishConfigSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickRedPointKey;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.edit.IMAbEditMsgShowRedDotExperiment;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.group.api.exp.ImThreadConfigsSetting;
import com.ss.android.ugc.aweme.im.internal.ILegacyService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImDebugInfoSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.FormatChatInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SelfStoryReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryReplyContent;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes29.dex */
public abstract class LongClickFuncBtn {
    public static final Set<LongClickFuncBtn> LJ;
    public static final C1709740uU5 LJFF;
    public static final C1709850uUG LJI;
    public static final C1709770uU8 LJII;
    public static final C1709750uU6 LJIIIIZZ;
    public final int LIZ;
    public boolean LIZIZ = true;
    public Drawable LIZJ;
    public String LIZLLL;

    public abstract boolean LIZLLL(InterfaceC1709500uTh interfaceC1709500uTh);

    public boolean LJ() {
        return false;
    }

    public abstract int LJFF();

    public abstract String LJI();

    public abstract int LJII();

    public void LJIIIIZZ(Message message, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(btn, "btn");
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public abstract int LJIIJ();

    public void LJIIJJI(Context context, InterfaceC1709500uTh config, Message currentMsg, BaseContent baseContent, AbstractC1707130uPs abstractC1707130uPs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(currentMsg, "currentMsg");
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0uU6] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0uU5] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0uUG] */
    static {
        new Object() { // from class: X.0uUH
        };
        LJ = new LinkedHashSet();
        new LongClickFuncBtn() { // from class: X.0uPg
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.osd;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                if (this.LIZIZ) {
                    return R.drawable.im_ic_long_cancel_hades_love;
                }
                return R.drawable.im_ic_long_select_hades_love;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                if (this.LIZIZ) {
                    return "like_cancel";
                }
                return "like";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                if (this.LIZIZ) {
                    return R.string.__res_0x7f113bf3;
                }
                return R.string.__res_0x7f11439f;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LJFF();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIJJI(Context context, InterfaceC1709500uTh config, Message currentMsg, BaseContent baseContent, AbstractC1707130uPs abstractC1707130uPs) {
                boolean zLIZLLL;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(currentMsg, "currentMsg");
                if (abstractC1707130uPs != null) {
                    abstractC1707130uPs.LIZJ();
                    zLIZLLL = abstractC1707130uPs.LIZLLL("[爱心]");
                } else {
                    zLIZLLL = false;
                }
                this.LIZIZ = zLIZLLL;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                String uuid;
                InterfaceC1702220uHx interfaceC1702220uHx;
                C1709700uU1 c1709700uU1;
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                if ((handler instanceof C1709700uU1) && (c1709700uU1 = (C1709700uU1) handler) != null && c1709700uU1.LIZIZ != null) {
                    C1709700uU1 c1709700uU12 = (C1709700uU1) handler;
                    c1709700uU12.getClass();
                    Function0<Unit> function0 = c1709700uU12.LIZIZ;
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                }
                Context context = btn.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C778050UXg c778050UXgLIZ = C1707030uPi.LIZ(context);
                if (c778050UXgLIZ == null || (uuid = message.getUuid()) == null || (interfaceC1702220uHx = (InterfaceC1702220uHx) ((LinkedHashMap) c778050UXgLIZ.a).get(uuid)) == null) {
                    return;
                }
                interfaceC1702220uHx.LIZ();
            }
        };
        new C1709760uU7();
        new LongClickFuncBtn() { // from class: X.0uTn
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.a96;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                if (this.LIZIZ) {
                    return R.drawable.im_ic_audio_text_close;
                }
                return R.drawable.im_ic_audio_text_open;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                if (this.LIZIZ) {
                    return "fold_text";
                }
                return "to_text";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                if (this.LIZIZ) {
                    return R.string.__res_0x7f113b63;
                }
                return R.string.__res_0x7f113b64;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LJIJJLI();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                handler.LJ(btn);
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIJJI(Context context, InterfaceC1709500uTh config, Message currentMsg, BaseContent baseContent, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(currentMsg, "currentMsg");
                this.LIZIZ = config.LJIJJ();
            }
        };
        LJFF = new LongClickFuncBtn() { // from class: X.0uU5
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                return R.drawable.im_ic_long_click_collect;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                return "favourite";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.v2u;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                return R.string.__res_0x7f113d2b;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LJJI();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                handler.LIZJ(btn);
            }
        };
        new LongClickFuncBtn() { // from class: X.0uTq
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                return R.drawable.im_ic_chat_long_click_edit;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                return "media_message_edit";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.k_z_res_0x7f0a4ca8;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                return R.string.__res_0x7f114438;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LJJIFFI();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                handler.LJIIIIZZ(btn);
            }
        };
        new LongClickFuncBtn() { // from class: X.0uTs
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                return R.drawable.im_find_similar;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                return "similar_emoji";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.iqk;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                return R.string.__res_0x7f113fd9;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LJIJI();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                handler.LIZ(btn);
            }
        };
        new LongClickFuncBtn() { // from class: X.0uTr
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                return R.drawable.im_see_serial_icon;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                return "open_album";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.xmg;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                return R.string.__res_0x7f113ea5;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LIZJ();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                handler.LJIIIZ(btn);
            }
        };
        LJI = new LongClickFuncBtn() { // from class: X.0uUG
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                return R.drawable.im_ic_long_click_copy;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                return "copy";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.e8w;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                if (this.LIZIZ) {
                    return R.string.__res_0x7f113da3;
                }
                return R.string.__res_0x7f113daa;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LJIIJJI();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                handler.LJIIZILJ(btn, c0mzq);
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIJJI(Context context, InterfaceC1709500uTh config, Message currentMsg, BaseContent baseContent, AbstractC1707130uPs abstractC1707130uPs) {
                boolean z;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(currentMsg, "currentMsg");
                if (!(baseContent instanceof StoryReplyContent) && !(baseContent instanceof SelfStoryReplyContent)) {
                    z = true;
                } else {
                    z = false;
                }
                this.LIZIZ = z;
            }
        };
        LJII = new C1709770uU8();
        new LongClickFuncBtn() { // from class: X.0uUA
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                return "thread";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id._0hc_res_0x7f0aac90;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                return R.string.__res_0x7f114b33;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LJ() {
                return C1712300uYD.LIZ(LongClickRedPointKey.THREAD);
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                if (Intrinsics.areEqual(ImThreadConfigsSetting.LIZLLL(), "讨论")) {
                    return R.drawable.im_thread_entrance_ic;
                }
                return R.drawable.im_ic_comment;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LIZLLL();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LIZIZ(View rootView, TextView btn) {
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                super.LIZIZ(rootView, btn);
                btn.setText(ImThreadConfigsSetting.LIZLLL());
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LIZJ(TextView btn, View rootView, C1709880uUJ config) {
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(config, "config");
                super.LIZJ(btn, rootView, config);
                btn.setText(ImThreadConfigsSetting.LIZLLL());
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                Boolean entranceGuide = ImThreadConfigsSetting.LIZIZ().getEntranceGuide();
                if (entranceGuide != null && entranceGuide.booleanValue()) {
                    C1712300uYD.LIZIZ(LongClickRedPointKey.THREAD);
                }
                handler.LIZLLL(btn);
            }
        };
        new LongClickFuncBtn() { // from class: X.0uP6
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                return R.drawable.im_ic_long_click_multi_choose;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                return "multi";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.k_a_res_0x7f0a4cb7;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                return R.string.__res_0x7f1144f9;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LJJ();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                Context context = btn.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                RipsScene ripsScene = RipsScene.ChatRoom;
                ListLogicApi listLogicApi = (ListLogicApi) RipsDslKt.getRipsService(context, ListLogicApi.class, ripsScene);
                if (listLogicApi != null) {
                    listLogicApi.handleMsgSelected(true, message);
                }
                Context context2 = btn.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(context2, ChatRoomStateServiceLogic.class, ripsScene);
                if (chatRoomStateServiceLogic != null) {
                    chatRoomStateServiceLogic.LJIIZILJ(ChatRoomState.MULTI_CHOOSE, "multi_select", "long_click_panel");
                }
            }
        };
        new LongClickFuncBtn() { // from class: X.0uUC
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                return R.drawable.im_ic_chat_long_click_edit;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                return "edit";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.hfb;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                return R.string.__res_0x7f113e8c;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LJ() {
                if (C970320bFT.LIZ()) {
                    if (C970320bFT.LIZ()) {
                        IMKevaConfig.Companion.getClass();
                        C1750190vXK.LIZ().setEditRedDotShowTime(C1750190vXK.LIZ().getEditRedDotShowTime() + 1);
                    }
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LIZ();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                IMKevaConfig.Companion.getClass();
                IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
                IMAbEditMsgShowRedDotExperiment.LIZ.getClass();
                iMKevaConfigLIZ.setEditRedDotShowTime(((C958640awd) IMAbEditMsgShowRedDotExperiment.LIZJ.getValue()).LIZIZ());
                handler.LJIIJJI(btn);
            }
        };
        new LongClickFuncBtn() { // from class: X.0uU3
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                return R.drawable.im_ic_long_click_recall;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                return "recall";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.vi3;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                return R.string.__res_0x7f114723;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LJIL();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                handler.LJIILLIIL(btn);
            }
        };
        LJIIIIZZ = new LongClickFuncBtn() { // from class: X.0uU6
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                return R.drawable.im_ic_chat_long_click_search;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                return "search";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.xhq;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                return R.string.__res_0x7f1148f4;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.x0();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                handler.LJIILIIL(btn, c0mzq);
            }
        };
        new LongClickFuncBtn() { // from class: X.0uTo
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                return R.drawable.im_ic_long_click_delete;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                return "delete";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.fvk;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                return R.string.__res_0x7f113e4e;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LJIILJJIL();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                handler.LJIILJJIL(btn);
            }
        };
        new LongClickFuncBtn() { // from class: X.0uTu
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                return R.drawable.__res_0x7f083038;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                return "report";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.rmp;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                return R.string.__res_0x7f11489e;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LJIILLIIL();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIIZZ(Message message, SessionInfo sessionInfo) {
                Intrinsics.checkNotNullParameter(message, "message");
                String str = C1848800y6N.LIZ;
                String conversationId = message.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                C1848800y6N.LJZI(conversationId, "long_press");
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                handler.LJIJJ(btn);
            }
        };
        new LongClickFuncBtn() { // from class: X.0uU9
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                return R.drawable.im_ic_long_click_publish;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                return "publish";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.rmk;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                return R.string.__res_0x7f1144e1;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LJ() {
                return C1712300uYD.LIZ(LongClickRedPointKey.PUBLISH);
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LJIIIZ();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LIZIZ(View rootView, TextView btn) {
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                super.LIZIZ(rootView, btn);
                String strLJIIJ = IMMsgPublishConfigSetting.LIZJ().LJIIJ();
                if (!TextUtils.isEmpty(strLJIIJ)) {
                    btn.setText(strLJIIJ);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIIZZ(Message message, SessionInfo sessionInfo) {
                String formatEnterFrom;
                SingleSessionInfo singleSessionInfo;
                FormatChatInfo formatRoomInfo;
                Intrinsics.checkNotNullParameter(message, "message");
                if (sessionInfo != null && sessionInfo.isFormatChat()) {
                    if (!(sessionInfo instanceof SingleSessionInfo) || (singleSessionInfo = (SingleSessionInfo) sessionInfo) == null || (formatRoomInfo = singleSessionInfo.getFormatRoomInfo()) == null || (formatEnterFrom = formatRoomInfo.getFormatEnterFrom()) == null) {
                        formatEnterFrom = "chat";
                    }
                    new C1711390uWk(sessionInfo, "show", formatEnterFrom, "page_tool_bar").report();
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                handler.LJIIL(btn);
            }
        };
        new LongClickFuncBtn() { // from class: X.0uU4
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                return R.drawable.im_ic_top_message;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                return "top";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id._0zs_res_0x7f0aaf88;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                return R.string.__res_0x7f114649;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LIZIZ();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                handler.LJIJI(btn);
            }
        };
        new LongClickFuncBtn() { // from class: X.0uU0
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                return R.drawable.im_ic_untop_message;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                return "top_cancel";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id._3u8_res_0x7f0ac1b4;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                return R.string.__res_0x7f114889;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LJIIIIZZ();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                handler.LJII(btn);
            }
        };
        new LongClickFuncBtn() { // from class: X.0uTl
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.lcp;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                if (this.LIZIZ) {
                    return R.drawable.im_ic_shared_album_add;
                }
                return R.drawable.im_ic_shared_album_remove;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                if (this.LIZIZ) {
                    return "add_to_photo_album";
                }
                return "remove_from_photo_album";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                if (this.LIZIZ) {
                    return R.string.__res_0x7f113b09;
                }
                return R.string.__res_0x7f114888;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LJIJ();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                handler.LJIJ(btn);
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIJJI(Context context, InterfaceC1709500uTh config, Message currentMsg, BaseContent baseContent, AbstractC1707130uPs abstractC1707130uPs) {
                boolean z;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(currentMsg, "currentMsg");
                super.LJIIJJI(context, config, currentMsg, baseContent, abstractC1707130uPs);
                C1838840xqJ.LIZIZ.LIZLLL().permission();
                if (C559050LpU.LIZ.LIZLLL(currentMsg) != AlbumState.IN_ALBUM) {
                    z = true;
                } else {
                    z = false;
                }
                this.LIZIZ = z;
            }
        };
        new LongClickFuncBtn() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn$Companion$AIFEEDBACK$1
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                return R.drawable.__res_0x7f083038;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                return "feedback";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.ydj;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                return R.string.__res_0x7f1132ee;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LJIIZILJ();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) throws JSONException {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                if (C1709660uTx.LIZ(message) != null) {
                    C1709650uTw c1709650uTw = C1706420uOj.q;
                    Context context = btn.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    c1709650uTw.getClass();
                    C1709650uTw.LIZ(message, context);
                    return;
                }
                ChatRoomApiUtil.replyFeedPopup(new C408040FsV(Long.valueOf(message.getSender()), message.getConversationId(), Long.valueOf(message.getConversationShortId()))).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS507S0200000_34(btn, message, 79), 56), new AConsumerS121S0100000_34(AFLambdaS365S0000000_12.get$arr$(345), 56));
            }
        };
        new LongClickFuncBtn() { // from class: X.0uPk
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.ydi;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                if (this.LIZIZ) {
                    return R.drawable.im_ic_thumbsdown;
                }
                return R.drawable.im_ic_thumbsdown_selected;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                if (this.LIZIZ) {
                    return "dislike";
                }
                return "dislike_cancel";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                if (this.LIZIZ) {
                    return R.string.__res_0x7f1166dd;
                }
                return R.string.__res_0x7f1166de;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LJ();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                if (abstractC1707130uPs != null) {
                    abstractC1707130uPs.LIZIZ();
                    ((C1707200uPz) abstractC1707130uPs).LJIIIIZZ(message, "[弱]", "long_press");
                    if (this.LIZIZ) {
                        C1709650uTw c1709650uTw = C1706420uOj.q;
                        String conversationId = message.getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                        c1709650uTw.getClass();
                        C1709650uTw.LIZIZ(message, conversationId, true);
                        return;
                    }
                    return;
                }
                IMLog.e("DislikePetAIItem", "getDefaultDislikeEmojiKey failed");
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIJJI(Context context, InterfaceC1709500uTh config, Message currentMsg, BaseContent baseContent, AbstractC1707130uPs abstractC1707130uPs) {
                boolean zLIZLLL;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(currentMsg, "currentMsg");
                if (abstractC1707130uPs != null) {
                    abstractC1707130uPs.LIZIZ();
                    zLIZLLL = abstractC1707130uPs.LIZLLL("[弱]");
                } else {
                    zLIZLLL = false;
                }
                this.LIZIZ = !zLIZLLL;
            }
        };
        new LongClickFuncBtn() { // from class: X.0uTm
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                return "group_favorites";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.k85;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                if (this.LIZIZ) {
                    return R.drawable.im_ic_collect;
                }
                return R.drawable.im_ic_has_collected;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                if (this.LIZIZ) {
                    return R.string.__res_0x7f1140c4;
                }
                return R.string.__res_0x7f11425a;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LJIILL();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                handler.LJIILL(btn);
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIJJI(Context context, InterfaceC1709500uTh config, Message currentMsg, BaseContent baseContent, AbstractC1707130uPs abstractC1707130uPs) {
                boolean z;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(currentMsg, "currentMsg");
                super.LJIIJJI(context, config, currentMsg, baseContent, abstractC1707130uPs);
                if (C1838840xqJ.LIZIZ.LIZ().LJIIL(currentMsg) != CollectState.HAS_COLLECTED) {
                    z = true;
                } else {
                    z = false;
                }
                this.LIZIZ = z;
            }
        };
        new LongClickFuncBtn() { // from class: X.0uTp
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                return R.drawable.im_dressup_longclick_btn;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                return "decorate";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.k6n;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                return R.string.__res_0x7f113e83;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return config.LJIIJ();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                handler.LJI(btn);
            }
        };
        new LongClickFuncBtn() { // from class: X.0uUB
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.lt6;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                return R.string.__res_0x7f1142ee;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                if (ABIMLongPressPanelOpt.LIZ()) {
                    return R.drawable.im_ic_message_debug;
                }
                return R.drawable.im_ic_long_click_share;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                C1754270vdu.LJFF().LJJIIJ();
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                ILegacyService iLegacyServiceLJFF = C1754270vdu.LJFF();
                Context context = btn.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                iLegacyServiceLJFF.LJJIJLIJ(context);
            }
        };
        new LongClickFuncBtn() { // from class: X.0uUE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final String LJI() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJII() {
                return R.id.rl__res_0x7f0a7485;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJIIJ() {
                return R.string.__res_0x7f113e49;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final int LJFF() {
                if (ABIMLongPressPanelOpt.LIZ()) {
                    return R.drawable.im_ic_message_debug;
                }
                return R.drawable.im_ic_long_click_share;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final boolean LIZLLL(InterfaceC1709500uTh config) {
                Intrinsics.checkNotNullParameter(config, "config");
                ((Boolean) ImDebugInfoSetting.LIZ.getValue()).booleanValue();
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
            public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(btn, "btn");
                Intrinsics.checkNotNullParameter(message, "message");
                handler.LIZIZ(btn, message);
            }
        };
    }

    public LongClickFuncBtn(int i) {
        this.LIZ = i;
        Iterator<LongClickFuncBtn> it = LJ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            LongClickFuncBtn next = it.next();
            if (next.LIZ == this.LIZ) {
                if (next != null) {
                    IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LongClickFuncBtn-registerFunc already registered, ");
                    sb.append(this);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                }
            }
        }
        LJ.add(this);
    }

    public final void LIZ(View rootView, TextView btn) {
        C1709880uUJ c1709880uUJ;
        Intrinsics.checkNotNullParameter(btn, "btn");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Map<String, C1709880uUJ> mapLIZ = C1712280uYB.LIZ().LIZ();
        if (mapLIZ != null && (c1709880uUJ = mapLIZ.get(LJI())) != null && IMExtensionsKt.isNonNullOrEmpty(c1709880uUJ.LIZ())) {
            LIZJ(btn, rootView, c1709880uUJ);
        } else {
            LIZIZ(rootView, btn);
        }
        if (ABIMLongPressPanelOpt.LIZ()) {
            btn.setCompoundDrawablePadding(2);
        }
        if (LJ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.red_dot).setVisibility(0);
        }
    }

    public void LIZIZ(View rootView, TextView btn) {
        Intrinsics.checkNotNullParameter(btn, "btn");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Context context = btn.getContext();
        btn.setText(context.getString(LJIIJ()));
        btn.setId(LJII());
        SceneContextHookUtil.setViewInvokePoint(btn, "com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn.bindRemote()");
        Drawable drawable = ContextCompat.getDrawable(context, LJFF());
        if (drawable != null) {
            Context context2 = btn.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            int iLJI = ZoomUtils.LJI(context2, 26);
            drawable.setBounds(0, 0, iLJI, iLJI);
        } else {
            drawable = null;
        }
        TextViewCompat.setCompoundDrawablesRelative(btn, null, drawable, null, null);
    }

    public void LIZJ(final TextView btn, View rootView, C1709880uUJ config) {
        final String strLIZ;
        Rect rect;
        Rect rect2;
        Intrinsics.checkNotNullParameter(btn, "btn");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(config, "config");
        String strLIZJ = config.LIZJ();
        if (strLIZJ == null || !(!StringsKt__StringsKt.isBlank(strLIZJ))) {
            strLIZJ = btn.getContext().getString(LJIIJ());
            Intrinsics.checkNotNullExpressionValue(strLIZJ, "getString(...)");
        }
        btn.setText(strLIZJ);
        btn.setId(LJII());
        SceneContextHookUtil.setViewInvokePoint(btn, "com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn.bindRemote()");
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            strLIZ = config.LIZIZ();
        } else {
            strLIZ = config.LIZ();
        }
        Context context = btn.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final int iLJI = ZoomUtils.LJI(context, 26);
        if (this.LIZJ != null && Intrinsics.areEqual(this.LIZLLL, strLIZ)) {
            Drawable drawable = this.LIZJ;
            if (drawable != null) {
                Drawable drawable2 = btn.getCompoundDrawables()[1];
                if (drawable2 == null || (rect2 = drawable2.getBounds()) == null) {
                    rect2 = new Rect(0, 0, iLJI, iLJI);
                }
                drawable.setBounds(rect2);
            }
            btn.setCompoundDrawables(null, this.LIZJ, null, null);
            return;
        }
        Drawable drawable3 = ContextCompat.getDrawable(btn.getContext(), LJFF());
        if (drawable3 != null) {
            Drawable drawable4 = btn.getCompoundDrawables()[1];
            if (drawable4 == null || (rect = drawable4.getBounds()) == null) {
                rect = new Rect(0, 0, iLJI, iLJI);
            }
            drawable3.setBounds(rect);
        }
        btn.setCompoundDrawables(null, drawable3, null, null);
        LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load((Object) strLIZ);
        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.with(btn.getContext());
        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.loadBitmap(new DummyImageLoadListener() { // from class: X.0uUD
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                Drawable bitmapDrawable;
                Rect rect3;
                LongClickFuncBtn longClickFuncBtn = this.a;
                longClickFuncBtn.LIZLLL = strLIZ;
                if (bitmap == null) {
                    bitmapDrawable = ContextCompat.getDrawable(btn.getContext(), this.a.LJFF());
                } else {
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                longClickFuncBtn.LIZJ = bitmapDrawable;
                Drawable drawable5 = this.a.LIZJ;
                if (drawable5 != null) {
                    Drawable drawable6 = btn.getCompoundDrawables()[1];
                    if (drawable6 == null || (rect3 = drawable6.getBounds()) == null) {
                        int i = iLJI;
                        rect3 = new Rect(0, 0, i, i);
                    }
                    drawable5.setBounds(rect3);
                }
                btn.setCompoundDrawables(null, this.a.LIZJ, null, null);
            }
        });
    }
}
