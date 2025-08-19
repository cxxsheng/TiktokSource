package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif;

import X.C05I4;
import X.C0IF4;
import X.C1731140v2b;
import X.C1746310vR4;
import X.C1746320vR5;
import X.C559630LqQ;
import X.InterfaceC1746370vRA;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.LottieAnimCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LottieAnimCellUI extends AbsCellUI<LottieAnimState> {
    public EmojiContent content;
    public Message currentMessage;
    public C1731140v2b lottieAnimViewStub;
    public LottieComposition mLottieComposition;
    public Handler mUiHandler;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.k_i_res_0x7f0a4c97;
    }

    public final boolean canPlayLiteLottieAnimation() {
        Message message = this.currentMessage;
        Message message2 = null;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        if (message.getLocalExt() != null) {
            Message message3 = this.currentMessage;
            if (message3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            } else {
                message2 = message3;
            }
            return Intrinsics.areEqual("true", message2.getLocalExt().get("ext_first_lite_emoji_msg"));
        }
        return false;
    }

    public final void playLightAnimation() {
        boolean z;
        EmojiContent emojiContent = this.content;
        if (emojiContent != null && emojiContent.getType() == 505) {
            z = true;
        } else {
            z = false;
        }
        C1731140v2b c1731140v2b = null;
        if (z) {
            C1731140v2b c1731140v2b2 = this.lottieAnimViewStub;
            if (c1731140v2b2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieAnimViewStub");
            } else {
                c1731140v2b = c1731140v2b2;
            }
            c1731140v2b.LIZJ();
            return;
        }
        EmojiContent emojiContent2 = this.content;
        if (emojiContent2 == null || emojiContent2.getType() != 506 || this.mLottieComposition == null) {
            return;
        }
        C1731140v2b c1731140v2b3 = this.lottieAnimViewStub;
        if (c1731140v2b3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieAnimViewStub");
        } else {
            c1731140v2b = c1731140v2b3;
        }
        c1731140v2b.LIZLLL(this.mLottieComposition);
    }

    private final void showAnimationWithFile(File file) {
        try {
            LottieCompositionFactory.fromJsonInputStream(new FileInputStream(file), C0IF4.LIZJ(file)).addListener(new LottieListener() { // from class: X.0v2B
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    final LottieComposition result = (LottieComposition) obj;
                    Intrinsics.checkNotNullParameter(result, "result");
                    LottieAnimCellUI lottieAnimCellUI = this.LIZ;
                    lottieAnimCellUI.mLottieComposition = result;
                    C1731140v2b c1731140v2b = null;
                    if (lottieAnimCellUI.canPlayLiteLottieAnimation()) {
                        Message message = this.LIZ.currentMessage;
                        if (message == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                            message = null;
                        }
                        message.addLocalExt("ext_first_lite_emoji_msg", "false");
                        C1731140v2b c1731140v2b2 = this.LIZ.lottieAnimViewStub;
                        if (c1731140v2b2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("lottieAnimViewStub");
                        } else {
                            c1731140v2b = c1731140v2b2;
                        }
                        c1731140v2b.LJFF(result);
                        LottieAnimCellUI lottieAnimCellUI2 = this.LIZ;
                        if (lottieAnimCellUI2.mUiHandler == null) {
                            TransmitHandler transmitHandler = new TransmitHandler();
                            QmiHandler.setName2(transmitHandler, "LottieAnimCellUI$showAnimationWithFile$1_onResult_mUiHandler");
                            lottieAnimCellUI2.mUiHandler = transmitHandler;
                        }
                        final LottieAnimCellUI lottieAnimCellUI3 = this.LIZ;
                        Handler handler = lottieAnimCellUI3.mUiHandler;
                        if (handler != null) {
                            handler.postDelayed(new Runnable() { // from class: X.0v2J
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1731140v2b c1731140v2b3 = lottieAnimCellUI3.lottieAnimViewStub;
                                    if (c1731140v2b3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("lottieAnimViewStub");
                                        c1731140v2b3 = null;
                                    }
                                    c1731140v2b3.LIZLLL(result);
                                }
                            }, 200L);
                            return;
                        }
                        return;
                    }
                    C1731140v2b c1731140v2b3 = this.LIZ.lottieAnimViewStub;
                    if (c1731140v2b3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lottieAnimViewStub");
                    } else {
                        c1731140v2b = c1731140v2b3;
                    }
                    c1731140v2b.LJFF(result);
                }
            });
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.gif3.LottieAnimCellUI", "saniwfi", "java/io/FileNotFoundException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 12);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FileNotFoundException = ");
            sb.append(e);
            IMLog.e("EmojiViewHolder", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewStub viewStub = new ViewStub(context);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d1cf5);
        this.lottieAnimViewStub = new C1731140v2b(viewStub);
        return viewStub;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((LottieAnimState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(LottieAnimState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message message = state.getMessage();
        if (message == null) {
            return;
        }
        this.currentMessage = message;
        this.content = state.getContent();
        EmojiContent content = state.getContent();
        if (content != null) {
            C1731140v2b c1731140v2b = null;
            Message message2 = null;
            C1731140v2b c1731140v2b2 = null;
            C1731140v2b c1731140v2b3 = null;
            C1731140v2b c1731140v2b4 = null;
            this.mLottieComposition = null;
            Handler handler = this.mUiHandler;
            if (handler != null) {
                QmiHandler.removeCallbacksAndMessages2(handler, null);
            }
            if (content.getType() == 505) {
                C1731140v2b c1731140v2b5 = this.lottieAnimViewStub;
                if (c1731140v2b5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lottieAnimViewStub");
                    c1731140v2b5 = null;
                }
                c1731140v2b5.setVisibility(0);
                if (canPlayLiteLottieAnimation()) {
                    Message message3 = this.currentMessage;
                    if (message3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                    } else {
                        message2 = message3;
                    }
                    message2.addLocalExt("ext_first_lite_emoji_msg", "false");
                    if (this.mUiHandler == null) {
                        TransmitHandler transmitHandler = new TransmitHandler();
                        QmiHandler.setName2(transmitHandler, "LottieAnimCellUI_onBindState_mUiHandler");
                        this.mUiHandler = transmitHandler;
                    }
                    Handler handler2 = this.mUiHandler;
                    if (handler2 != null) {
                        handler2.postDelayed(new Runnable() { // from class: X.0v2L
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1731140v2b c1731140v2b6 = this.a.lottieAnimViewStub;
                                if (c1731140v2b6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("lottieAnimViewStub");
                                    c1731140v2b6 = null;
                                }
                                c1731140v2b6.LIZJ();
                            }
                        }, 200L);
                        return;
                    }
                    return;
                }
                C1731140v2b c1731140v2b6 = this.lottieAnimViewStub;
                if (c1731140v2b6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lottieAnimViewStub");
                } else {
                    c1731140v2b2 = c1731140v2b6;
                }
                c1731140v2b2.LJ();
                return;
            }
            if (state.getMessage().getMsgType() == 5 && content.getType() == 506) {
                File file = new File(C1746310vR4.LIZ(content.getLightResUrl()));
                if (file.exists()) {
                    C1731140v2b c1731140v2b7 = this.lottieAnimViewStub;
                    if (c1731140v2b7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lottieAnimViewStub");
                    } else {
                        c1731140v2b3 = c1731140v2b7;
                    }
                    c1731140v2b3.setVisibility(0);
                    showAnimationWithFile(file);
                    return;
                }
                C1731140v2b c1731140v2b8 = this.lottieAnimViewStub;
                if (c1731140v2b8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lottieAnimViewStub");
                } else {
                    c1731140v2b4 = c1731140v2b8;
                }
                c1731140v2b4.setVisibility(8);
                C1746320vR5.LIZJ().LIZIZ(content.getLightResUrl(), new InterfaceC1746370vRA() { // from class: X.0v2Q
                    @Override // X.InterfaceC1746370vRA
                    public final void LIZIZ(double d) {
                    }

                    @Override // X.InterfaceC1746370vRA
                    public final void LIZJ(C558620Lon c558620Lon) {
                    }

                    @Override // X.InterfaceC1746370vRA
                    public final void onSuccess(String filePath, UrlModel urlModel) {
                        Intrinsics.checkNotNullParameter(filePath, "filePath");
                    }
                });
                return;
            }
            C1731140v2b c1731140v2b9 = this.lottieAnimViewStub;
            if (c1731140v2b9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieAnimViewStub");
            } else {
                c1731140v2b = c1731140v2b9;
            }
            c1731140v2b.setVisibility(8);
        }
    }
}
