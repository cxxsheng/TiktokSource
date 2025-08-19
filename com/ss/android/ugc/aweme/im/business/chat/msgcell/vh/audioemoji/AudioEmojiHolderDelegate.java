package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.audioemoji;

import X.C1730870v2A;
import X.C1750930vYW;
import X.C1751290vZ6;
import X.C1751420vZJ;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.view.AudioEmojiPlayView;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.AudioEmojiPlayHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioEmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class AudioEmojiHolderDelegate {
    public final AudioEmojiPlayHelper LIZ;
    public final SessionInfo LIZIZ;
    public AudioEmojiContent LIZJ;
    public Message LIZLLL;
    public C1730870v2A LJ;
    public C1730870v2A LJFF;
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 528));
    public boolean LJII = true;

    public final boolean LIZIZ() {
        AudioEmojiContent audioEmojiContent = this.LIZJ;
        if (audioEmojiContent != null && audioEmojiContent.getType() == 514) {
            StateHelper stateHelper = StateHelper.LIZ;
            SessionInfo sessionInfo = this.LIZIZ;
            stateHelper.getClass();
            if (!StateHelper.LJIILL(sessionInfo)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public AudioEmojiHolderDelegate(AudioEmojiPlayHelper audioEmojiPlayHelper, SessionInfo sessionInfo) {
        this.LIZ = audioEmojiPlayHelper;
        this.LIZIZ = sessionInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(boolean r13, java.lang.String r14, int r15) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.audioemoji.AudioEmojiHolderDelegate.LIZJ(boolean, java.lang.String, int):void");
    }

    public final void LIZLLL(String str, C1730870v2A c1730870v2A, AudioPlayStatus playStatus, Float f) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(playStatus, "playStatus");
        if (c1730870v2A == null) {
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePlayStatus,uuid=");
        sb.append(str);
        sb.append(",playStatus=");
        sb.append(playStatus);
        sb.append(",progress=");
        sb.append(f);
        IMLog.LIZ(StringBuilderCache.release(sb));
        int i = C1750930vYW.LIZ[playStatus.ordinal()];
        long j = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        switch (i) {
            case 1:
            case 2:
            case 3:
                break;
            case 4:
                AudioEmojiContent audioEmojiContent = this.LIZJ;
                if (audioEmojiContent != null) {
                    long voiceDuration = audioEmojiContent.getVoiceDuration();
                    if (voiceDuration != 0) {
                        j = voiceDuration;
                    }
                }
                AudioEmojiPlayView audioEmojiPlayView = c1730870v2A.a;
                if (audioEmojiPlayView != null) {
                    audioEmojiPlayView.LIZJ(j);
                    break;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updatePlayStatus-");
                sb2.append(playStatus);
                String from = StringBuilderCache.release(sb2);
                Intrinsics.checkNotNullParameter(from, "from");
                AudioEmojiPlayView audioEmojiPlayView2 = c1730870v2A.a;
                if (audioEmojiPlayView2 != null) {
                    audioEmojiPlayView2.LIZLLL(from);
                    break;
                }
                break;
            case 9:
                AudioEmojiContent audioEmojiContent2 = this.LIZJ;
                if (audioEmojiContent2 != null) {
                    long voiceDuration2 = audioEmojiContent2.getVoiceDuration();
                    if (voiceDuration2 != 0) {
                        j = voiceDuration2;
                    }
                }
                AudioEmojiPlayView audioEmojiPlayView3 = c1730870v2A.a;
                if (audioEmojiPlayView3 == null || !audioEmojiPlayView3.LIZ()) {
                    IMLog.LIZJ("notify progress but view not start, call startPlay");
                    float f2 = j;
                    if (f != null) {
                        fFloatValue = f.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    float f3 = f2 * (1.0f - fFloatValue);
                    AudioEmojiPlayView audioEmojiPlayView4 = c1730870v2A.a;
                    if (audioEmojiPlayView4 != null) {
                        audioEmojiPlayView4.LIZJ((long) f3);
                        break;
                    }
                }
                break;
            default:
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("uuid=");
                sb3.append(str);
                sb3.append(", not handle,playStatus=");
                sb3.append(playStatus);
                IMLog.LIZ(StringBuilderCache.release(sb3));
                break;
        }
    }

    public final void LIZ(Message msg, EmojiContent content, boolean z, View view, View view2) {
        C1730870v2A c1730870v2A;
        ViewStub viewStub;
        AudioEmojiPlayHelper audioEmojiPlayHelper;
        Long l;
        String str;
        Long longOrNull;
        String uuid;
        Float fValueOf;
        Message message;
        ViewStub viewStub2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(content, "content");
        if (msg.isSelf()) {
            if (this.LJ == null) {
                if (view != null) {
                    viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k4o);
                } else {
                    viewStub2 = null;
                }
                this.LJ = new C1730870v2A(viewStub2);
            }
            C1730870v2A c1730870v2A2 = this.LJ;
            if (c1730870v2A2 != null) {
                c1730870v2A2.setVisibility(0);
            }
            C1730870v2A c1730870v2A3 = this.LJ;
            if (c1730870v2A3 != null) {
                c1730870v2A3.LIZJ(content, new ALambdaS865S0100000_34(this, 529));
            }
            c1730870v2A = this.LJ;
            C1730870v2A c1730870v2A4 = this.LJFF;
            if (c1730870v2A4 != null) {
                c1730870v2A4.setVisibility(8);
            }
        } else {
            if (this.LJFF == null) {
                if (view2 != null) {
                    viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.k4p);
                } else {
                    viewStub = null;
                }
                this.LJFF = new C1730870v2A(viewStub);
            }
            C1730870v2A c1730870v2A5 = this.LJFF;
            if (c1730870v2A5 != null) {
                c1730870v2A5.setVisibility(0);
            }
            C1730870v2A c1730870v2A6 = this.LJFF;
            if (c1730870v2A6 != null) {
                c1730870v2A6.LIZJ(content, new ALambdaS865S0100000_34(this, 530));
            }
            c1730870v2A = this.LJFF;
            C1730870v2A c1730870v2A7 = this.LJ;
            if (c1730870v2A7 != null) {
                c1730870v2A7.setVisibility(8);
            }
        }
        if (c1730870v2A != null) {
            if (z) {
                View parentView = c1730870v2A.getParentView();
                if (parentView != null) {
                    parentView.setBackgroundResource(R.drawable.im_bg_back_quick_reply_icon_wallpaper);
                }
            } else {
                View parentView2 = c1730870v2A.getParentView();
                if (parentView2 != null) {
                    parentView2.setBackgroundResource(R.drawable.im_bg_back_quick_reply_icon);
                }
            }
        }
        AudioEmojiPlayHelper audioEmojiPlayHelper2 = this.LIZ;
        if (audioEmojiPlayHelper2 != null) {
            if (LIZIZ() && (message = this.LIZLLL) != null) {
                uuid = message.getUuid();
            } else {
                uuid = null;
            }
            C1751290vZ6 c1751290vZ6LIZJ = audioEmojiPlayHelper2.LIZJ(uuid);
            if (c1751290vZ6LIZJ != null) {
                String str2 = c1751290vZ6LIZJ.LIZIZ;
                AudioPlayStatus audioPlayStatus = c1751290vZ6LIZJ.LIZJ;
                C1751420vZJ c1751420vZJ = c1751290vZ6LIZJ.LJ;
                if (c1751420vZJ != null) {
                    fValueOf = Float.valueOf(c1751420vZJ.LIZLLL);
                } else {
                    fValueOf = null;
                }
                LIZLLL(str2, c1730870v2A, audioPlayStatus, fValueOf);
            }
        }
        if (msg.isSelf() && (audioEmojiPlayHelper = this.LIZ) != null && (l = audioEmojiPlayHelper.LIZIZ) != null && (str = msg.getLocalExt().get("ext_emoji_send_time")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            long jLongValue = longOrNull.longValue();
            if (jLongValue == l.longValue() && SystemClock.elapsedRealtime() - jLongValue < 5000) {
                LIZJ(false, "panelSend-auto", 3);
                AudioEmojiPlayHelper audioEmojiPlayHelper3 = this.LIZ;
                if (audioEmojiPlayHelper3 != null) {
                    audioEmojiPlayHelper3.LIZIZ = null;
                }
            }
        }
    }
}
