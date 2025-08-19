package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai;

import X.C05I4;
import X.C0FQE;
import X.C1706200uON;
import X.C1706630uP4;
import X.C1707880uR5;
import X.C1708980uSr;
import X.C1709040uSx;
import X.C1731290v2q;
import X.C1745320vPT;
import X.C413010G1g;
import X.C413020G1h;
import X.C522410KUa;
import X.C558280LoF;
import X.C967170bAO;
import Y.ACListenerS18S0200000_4;
import Y.AConsumerS121S0100000_34;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.drawable.RotatingDrawable;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AIMsgErrorRetryCellUI extends StubCellUI<AIMsgErrorRetryState> {
    public DuxButton iconView;
    public boolean isRotating;
    public View layoutView;
    public static final C1706200uON Companion = new Object() { // from class: X.0uON
    };
    public static final Set<String> mobMessageUUIDs = new LinkedHashSet();
    public static final int maxCount = 4;
    public static final String KEY_RETRY_COUNT = "a:error_retry_count";
    public static final String KEY_RETRY_LAST_CLICK_TIME = "a:error_retry_last_click_time";

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id._v_res_0x7f0a0667;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d1a73;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        this.iconView = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.k4h);
        this.layoutView = getMMyView();
        DuxButton duxButton = this.iconView;
        if (duxButton != null) {
            duxButton.setClickable(false);
        }
    }

    private final boolean canRotate(Message message) {
        String str;
        if (message == null) {
            return false;
        }
        Map<String, String> localExt = message.getLocalExt();
        long jLIZLLL = 0;
        if (localExt != null && (str = localExt.get(KEY_RETRY_LAST_CLICK_TIME)) != null) {
            jLIZLLL = C522410KUa.LIZLLL(0L, str);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - jLIZLLL >= 5000 || jCurrentTimeMillis <= jLIZLLL) {
            return false;
        }
        return true;
    }

    private final void mobClick(Message message) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> set = C1706630uP4.LIZ;
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1706630uP4.LIZ(conversationId, linkedHashMap, message.isSelf(), String.valueOf(message.getMsgId()), null);
        PlatformAbility.LIZIZ.getMobEvent().onEventV3("mp_im_ai_stream_message_loading_fail_retry_button_click", linkedHashMap);
    }

    private final void mobShow(Message message) {
        if (message == null) {
            return;
        }
        Set<String> set = mobMessageUUIDs;
        if (set.contains(message.getUuid())) {
            return;
        }
        String uuid = message.getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
        set.add(uuid);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> set2 = C1706630uP4.LIZ;
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1706630uP4.LIZ(conversationId, linkedHashMap, message.isSelf(), String.valueOf(message.getMsgId()), null);
        PlatformAbility.LIZIZ.getMobEvent().onEventV3("mp_im_ai_stream_message_loading_fail_retry_button_show", linkedHashMap);
    }

    private final void retryApi(Message message, AIMsgErrorRetryState aIMsgErrorRetryState) {
        Long lLIZJ;
        List<Message> listInvoke;
        if (message != null && (lLIZJ = C1708980uSr.LIZJ(message)) != null) {
            long jLongValue = lLIZJ.longValue();
            if (jLongValue < 0) {
                return;
            }
            Function0<List<Message>> msgListProvider = aIMsgErrorRetryState.getMsgListProvider();
            C413020G1h c413020G1h = null;
            if (msgListProvider != null) {
                listInvoke = msgListProvider.invoke();
            } else {
                listInvoke = null;
            }
            ArrayList arrayList = new ArrayList();
            if (listInvoke != null) {
                for (Message message2 : listInvoke) {
                    if (message2.getMsgId() == jLongValue) {
                        c413020G1h = new C413020G1h(Long.valueOf(jLongValue), Long.valueOf(message2.getMsgType()));
                    } else {
                        Long lLIZJ2 = C1708980uSr.LIZJ(message2);
                        if (lLIZJ2 != null && lLIZJ2.longValue() == jLongValue) {
                            arrayList.add(new C967170bAO(Long.valueOf(message2.getMsgId()), Integer.valueOf(C1731290v2q.LIZJ(message2)), Long.valueOf(message2.getMsgType())));
                        }
                    }
                }
            }
            ChatRoomApiUtil.LIZ.replyAIResponseRetry(new C413010G1g(String.valueOf(C1709040uSx.LIZIZ(message).getValue()), Long.valueOf(message.getSender()), Long.valueOf(C522410KUa.LJ(C0FQE.LIZ())), Long.valueOf(message.getConversationShortId()), c413020G1h, CollectionsKt___CollectionsKt.reversed(arrayList))).subscribeOn(Schedulers.io()).onErrorResumeNext(Observable.empty()).subscribe(new AConsumerS121S0100000_34(new ALambdaS257S0300000_34(this, message, aIMsgErrorRetryState, 10), 50), new AConsumerS121S0100000_34(new ALambdaS257S0300000_34(this, message, aIMsgErrorRetryState, 11), 50));
        }
    }

    public final void clickRetry(Message message, AIMsgErrorRetryState aIMsgErrorRetryState) {
        int iLIZIZ;
        String str;
        if (message == null || this.isRotating) {
            return;
        }
        Map<String, String> localExt = message.getLocalExt();
        if (localExt != null && (str = localExt.get(KEY_RETRY_COUNT)) != null) {
            iLIZIZ = C522410KUa.LIZIZ(0, str);
        } else {
            iLIZIZ = 0;
        }
        if (iLIZIZ < maxCount - 1) {
            mobClick(message);
            Map<String, String> localExt2 = message.getLocalExt();
            if (localExt2 != null) {
                localExt2.put(KEY_RETRY_COUNT, String.valueOf(iLIZIZ + 1));
            }
            Map<String, String> localExt3 = message.getLocalExt();
            if (localExt3 != null) {
                localExt3.put(KEY_RETRY_LAST_CLICK_TIME, String.valueOf(System.currentTimeMillis()));
            }
            C1745320vPT.LIZ().LJIIL(message, false);
            retryApi(message, aIMsgErrorRetryState);
            this.isRotating = true;
            DuxButton duxButton = this.iconView;
            if (duxButton != null) {
                RotatingDrawable rotatingDrawable = new RotatingDrawable(ContextCompat.getDrawable(getMMyView().getContext(), R.drawable.__res_0x7f082f23));
                rotatingDrawable.setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getMMyView().getContext(), R.color.TextPrimary));
                rotatingDrawable.d = 600L;
                rotatingDrawable.start();
                duxButton.setIcon(rotatingDrawable);
            }
            DuxButton duxButton2 = this.iconView;
            if (duxButton2 != null) {
                duxButton2.setBackground(null);
            }
            getMMyView().setClickable(false);
            getMMyView().setAlpha(0.5f);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((AIMsgErrorRetryState) c05i4, i, (List<? extends Object>) list);
    }

    public final void onNetworkChanged(Message message, AIMsgErrorRetryState aIMsgErrorRetryState, boolean z) {
        int iLIZIZ;
        RotatingDrawable rotatingDrawable;
        String str;
        Map<String, String> localExt = message.getLocalExt();
        if (localExt != null && (str = localExt.get(KEY_RETRY_COUNT)) != null) {
            iLIZIZ = C522410KUa.LIZIZ(0, str);
        } else {
            iLIZIZ = 0;
        }
        int i = maxCount;
        if (iLIZIZ == i - 1) {
            Map<String, String> localExt2 = message.getLocalExt();
            if (localExt2 != null) {
                localExt2.put(KEY_RETRY_COUNT, String.valueOf(i));
            }
            Function1<Unit, Unit> netListener = aIMsgErrorRetryState.getNetListener();
            if (netListener != null) {
                netListener.invoke(Unit.INSTANCE);
            }
        }
        if (z) {
            Map<String, String> localExt3 = message.getLocalExt();
            if (localExt3 != null) {
                localExt3.put(KEY_RETRY_LAST_CLICK_TIME, "0");
            }
            DuxButton duxButton = this.iconView;
            Drawable icon = null;
            if (duxButton != null) {
                icon = duxButton.getIcon();
            }
            if ((icon instanceof RotatingDrawable) && (rotatingDrawable = (RotatingDrawable) icon) != null) {
                rotatingDrawable.stop();
            }
            this.isRotating = false;
            getMMyView().setClickable(true);
            getMMyView().setAlpha(1.0f);
        }
        C1745320vPT.LIZ().LJIIL(message, true);
    }

    public void onBindState(AIMsgErrorRetryState state, int i, List<? extends Object> payloads) {
        String conversationId;
        Drawable icon;
        RotatingDrawable rotatingDrawable;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getCanShow()) {
            inflate();
            C1707880uR5.LJI(getMMyView());
            Message msg = state.getMsg();
            if (msg != null) {
                conversationId = msg.getConversationId();
            } else {
                conversationId = null;
            }
            if (C558280LoF.LJII(conversationId)) {
                View view = this.layoutView;
                if (view != null) {
                    view.setBackgroundResource(R.drawable.im_ai_msg_like_bg_stroke_with_background);
                }
            } else if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                View view2 = this.layoutView;
                if (view2 != null) {
                    view2.setBackgroundResource(R.drawable.im_ai_msg_like_bg_stroke_dark);
                }
            } else {
                View view3 = this.layoutView;
                if (view3 != null) {
                    view3.setBackgroundResource(R.drawable.im_ai_msg_like_bg_stroke);
                }
            }
            DuxButton duxButton = this.iconView;
            if (duxButton != null) {
                icon = duxButton.getIcon();
            } else {
                icon = null;
            }
            if (!(icon instanceof RotatingDrawable) || (rotatingDrawable = (RotatingDrawable) icon) == null) {
                rotatingDrawable = new RotatingDrawable(ContextCompat.getDrawable(getMMyView().getContext(), R.drawable.__res_0x7f082f23));
                rotatingDrawable.setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getMMyView().getContext(), R.color.TextPrimary));
                rotatingDrawable.d = 600L;
                DuxButton duxButton2 = this.iconView;
                if (duxButton2 != null) {
                    duxButton2.setIcon(rotatingDrawable);
                }
                DuxButton duxButton3 = this.iconView;
                if (duxButton3 != null) {
                    duxButton3.setBackground(null);
                }
            }
            if (canRotate(state.getMsg())) {
                if (!this.isRotating || !rotatingDrawable.isRunning()) {
                    this.isRotating = true;
                    rotatingDrawable.start();
                }
            } else {
                this.isRotating = false;
                rotatingDrawable.stop();
            }
            if (this.isRotating) {
                getMMyView().setClickable(false);
                getMMyView().setAlpha(0.5f);
            } else {
                getMMyView().setClickable(true);
                getMMyView().setAlpha(1.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMMyView(), new ACListenerS18S0200000_4(this, state, 185));
            mobShow(state.getMsg());
            return;
        }
        this.isRotating = false;
        C1707880uR5.LIZIZ(getMMyView());
        DuxButton duxButton4 = this.iconView;
        if (duxButton4 == null) {
            return;
        }
        duxButton4.setIcon(null);
    }
}
