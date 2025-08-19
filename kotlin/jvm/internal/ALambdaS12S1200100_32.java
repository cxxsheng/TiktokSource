package kotlin.jvm.internal;

import X.C1447190nec;
import X.C1578240r3z;
import X.C1578730r4m;
import X.C1578830r4w;
import X.C1578850r4y;
import X.C1592010rQC;
import X.C1636900sab;
import X.C1906007Rv;
import X.C1950207dh;
import X.C2359291HGy;
import X.C941030aUE;
import X.C961760b1f;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import android.animation.Animator;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.livehostapi.platform.depend.im.IMEmoji;
import com.bytedance.android.livesdk.interactivity.api.asr.model.AnchorAudioResponse;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelInteractivityEmojiChatMessage;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.ChannelChatResponse;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.asr.widget.AnchorAsrHintWidget;
import com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelGreetingManager;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes27.dex */
public class ALambdaS12S1200100_32 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S1200100_32 aLambdaS12S1200100_32, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS12S1200100_32.j3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("match failed cost=");
        sb.append(jCurrentTimeMillis);
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNull(th);
        C1950207dh.LIZIZ(strRelease, th);
        ((AnchorAsrHintWidget) aLambdaS12S1200100_32.l2).th(aLambdaS12S1200100_32.s0, (C1636900sab) aLambdaS12S1200100_32.l1);
        C1592010rQC.LJ(InteractivityMonitor.Event.AnchorAsrMatch, th, aLambdaS12S1200100_32.j3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S1200100_32 aLambdaS12S1200100_32, Object obj) throws JSONException {
        String str;
        C941030aUE c941030aUE = (C941030aUE) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS12S1200100_32.j3;
        AnchorAudioResponse anchorAudioResponse = (AnchorAudioResponse) c941030aUE.data;
        if (anchorAudioResponse != null && anchorAudioResponse.d != 0) {
            AnchorAsrHintWidget anchorAsrHintWidget = (AnchorAsrHintWidget) aLambdaS12S1200100_32.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("match success. textType=");
            sb.append(anchorAudioResponse.d);
            sb.append(" isToAll=");
            sb.append(anchorAudioResponse.e);
            sb.append(" cost=");
            sb.append(jCurrentTimeMillis);
            anchorAsrHintWidget.Kg(StringBuilderCache.release(sb));
            final AnchorAsrHintWidget anchorAsrHintWidget2 = (AnchorAsrHintWidget) aLambdaS12S1200100_32.l2;
            String str2 = aLambdaS12S1200100_32.s0;
            C1636900sab c1636900sab = (C1636900sab) aLambdaS12S1200100_32.l1;
            long j = c1636900sab.LJII;
            String str3 = anchorAudioResponse.c;
            Text text = anchorAudioResponse.a;
            String str4 = anchorAudioResponse.b;
            final String str5 = c1636900sab.LIZLLL;
            anchorAsrHintWidget2.getClass();
            C1447190nec.LJIIJJI++;
            ((HashMap) anchorAsrHintWidget2.j).put(str2, new C961760b1f(str3, text, str4));
            anchorAsrHintWidget2.uh(str2, j, str3, text, str4, false);
            if (anchorAsrHintWidget2.g == 2 && Intrinsics.areEqual(anchorAsrHintWidget2.e, str5)) {
                anchorAsrHintWidget2.g = 3;
                anchorAsrHintWidget2.d = null;
                LottieAnimationView lottieAnimationView = anchorAsrHintWidget2.a;
                if (lottieAnimationView != null) {
                    lottieAnimationView.pauseAnimation();
                    lottieAnimationView.loop(false);
                    lottieAnimationView.setMinAndMaxFrame(50, 79);
                    final long jCurrentTimeMillis2 = System.currentTimeMillis();
                    lottieAnimationView.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0r4o
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            anchorAsrHintWidget2.Kg("anim cancel");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                            AnchorAsrHintWidget anchorAsrHintWidget3 = anchorAsrHintWidget2;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("anim end. cost=");
                            sb2.append(jCurrentTimeMillis3);
                            anchorAsrHintWidget3.Kg(StringBuilderCache.release(sb2));
                            AnchorAsrHintWidget anchorAsrHintWidget4 = anchorAsrHintWidget2;
                            if (anchorAsrHintWidget4.g == 3 && Intrinsics.areEqual(anchorAsrHintWidget4.e, str5)) {
                                anchorAsrHintWidget2.reset();
                            }
                        }
                    });
                    lottieAnimationView.resumeAnimation();
                    ((ManyAnimator.Controller) anchorAsrHintWidget2.h.getValue()).LIZJ();
                }
            }
            String triggerType = ((C1636900sab) aLambdaS12S1200100_32.l1).LIZ;
            int i = anchorAudioResponse.d;
            boolean z = anchorAudioResponse.e;
            Intrinsics.checkNotNullParameter(triggerType, "triggerType");
            HashMap map = new HashMap();
            map.put("room_id", C1906007Rv.LIZ());
            map.put("trigger_type", triggerType);
            map.put("event_type", String.valueOf(i));
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("is_to_all", str);
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_voice_recognition_success", map, new Object[0]);
        } else {
            AnchorAsrHintWidget anchorAsrHintWidget3 = (AnchorAsrHintWidget) aLambdaS12S1200100_32.l2;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("match failed cost=");
            sb2.append(jCurrentTimeMillis);
            anchorAsrHintWidget3.Lg(StringBuilderCache.release(sb2));
            ((AnchorAsrHintWidget) aLambdaS12S1200100_32.l2).th(aLambdaS12S1200100_32.s0, (C1636900sab) aLambdaS12S1200100_32.l1);
        }
        C1592010rQC.LJFF(InteractivityMonitor.Event.AnchorAsrMatch, c941030aUE.logId, aLambdaS12S1200100_32.j3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS12S1200100_32 aLambdaS12S1200100_32, Object obj) {
        User user;
        long jLJIIL;
        boolean z;
        String string;
        InterfaceC1579180r5V interfaceC1579180r5VPB;
        InterfaceC1579180r5V interfaceC1579180r5VPB2;
        PropertyOwner propertyOwnerLIZ;
        InterfaceC1579180r5V interfaceC1579180r5VPB3;
        ChannelChatResponse channelChatResponse = (ChannelChatResponse) ((C941030aUE) obj).data;
        InterfaceC1579180r5V interfaceC1579180r5VPB4 = null;
        if (channelChatResponse == null) {
            C1578240r3z.LJ("room_channel_comment", "empty data", null);
        } else {
            long j = aLambdaS12S1200100_32.j3;
            long j2 = channelChatResponse.b;
            IBaseUser iBaseUser = channelChatResponse.g;
            if (iBaseUser instanceof User) {
                user = (User) iBaseUser;
            } else {
                user = null;
            }
            String str = channelChatResponse.h;
            String str2 = channelChatResponse.c;
            IText iText = channelChatResponse.d;
            if (!(iText instanceof Text)) {
                iText = null;
            }
            int i = channelChatResponse.i;
            RoomChannelInteractivityEmojiChatMessage roomChannelInteractivityEmojiChatMessage = new RoomChannelInteractivityEmojiChatMessage();
            CommonMessageData commonMessageData = new CommonMessageData();
            commonMessageData.messageId = j2;
            commonMessageData.channelId = j;
            commonMessageData.setDisplayText(iText);
            roomChannelInteractivityEmojiChatMessage.baseMessage = commonMessageData;
            roomChannelInteractivityEmojiChatMessage.b = user;
            roomChannelInteractivityEmojiChatMessage.c = str;
            roomChannelInteractivityEmojiChatMessage.d = str2;
            roomChannelInteractivityEmojiChatMessage.e = i;
            roomChannelInteractivityEmojiChatMessage.f = true;
            roomChannelInteractivityEmojiChatMessage.setHttpSendTime(((ChatChannelGreetingManager) aLambdaS12S1200100_32.l2).o);
            InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(((ChatChannelGreetingManager) aLambdaS12S1200100_32.l2).c);
            if (interfaceC1579000r5DLIZIZ != null) {
                interfaceC1579000r5DLIZIZ.hL(roomChannelInteractivityEmojiChatMessage);
            }
            C1578850r4y.LIZLLL(aLambdaS12S1200100_32.j3, 0L, "", aLambdaS12S1200100_32.s0);
            Boolean bool = C1578830r4w.LIZ;
            if (interfaceC1579000r5DLIZIZ != null) {
                interfaceC1579180r5VPB4 = interfaceC1579000r5DLIZIZ.PB(aLambdaS12S1200100_32.j3);
            }
            C1578830r4w.LIZIZ(interfaceC1579180r5VPB4, "IMEmoji", String.valueOf(channelChatResponse.b), ((ChatChannelGreetingManager) aLambdaS12S1200100_32.l2).o);
            long j3 = ((IMEmoji) aLambdaS12S1200100_32.l1).LIZ;
            InterfaceC1579000r5D interfaceC1579000r5DLIZIZ2 = ChatChannelUtils.LIZIZ(((ChatChannelGreetingManager) aLambdaS12S1200100_32.l2).c);
            if (interfaceC1579000r5DLIZIZ2 != null && (interfaceC1579180r5VPB3 = interfaceC1579000r5DLIZIZ2.PB(aLambdaS12S1200100_32.j3)) != null) {
                jLJIIL = interfaceC1579180r5VPB3.LJIIL();
            } else {
                jLJIIL = 0;
            }
            InterfaceC1579000r5D interfaceC1579000r5DLIZIZ3 = ChatChannelUtils.LIZIZ(((ChatChannelGreetingManager) aLambdaS12S1200100_32.l2).c);
            if (interfaceC1579000r5DLIZIZ3 != null && (interfaceC1579180r5VPB2 = interfaceC1579000r5DLIZIZ3.PB(aLambdaS12S1200100_32.j3)) != null && (propertyOwnerLIZ = interfaceC1579180r5VPB2.LIZ()) != null && ((Boolean) propertyOwnerLIZ.c).booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            String strValueOf = String.valueOf(aLambdaS12S1200100_32.j3);
            InterfaceC1579000r5D interfaceC1579000r5DLIZIZ4 = ChatChannelUtils.LIZIZ(((ChatChannelGreetingManager) aLambdaS12S1200100_32.l2).c);
            if (interfaceC1579000r5DLIZIZ4 == null || (interfaceC1579180r5VPB = interfaceC1579000r5DLIZIZ4.PB(aLambdaS12S1200100_32.j3)) == null || (string = Long.valueOf(interfaceC1579180r5VPB.LIZLLL()).toString()) == null) {
                string = "";
            }
            C1578730r4m.LJI("", "emoji", strValueOf, j3, jLJIIL, z, string);
        }
        ((ChatChannelGreetingManager) aLambdaS12S1200100_32.l2).n = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1200100_32(long j, AnchorAsrHintWidget anchorAsrHintWidget, String str, C1636900sab c1636900sab, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.l2 = anchorAsrHintWidget;
        this.s0 = str;
        this.l1 = c1636900sab;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1200100_32(long j, ChatChannelGreetingManager chatChannelGreetingManager, String str, IMEmoji iMEmoji, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.l2 = chatChannelGreetingManager;
        this.s0 = str;
        this.l1 = iMEmoji;
    }
}
