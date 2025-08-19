package kotlin.jvm.internal;

import X.C0A2M;
import X.C0C07;
import X.C12M5;
import X.C1621630sBy;
import X.C270860Acj;
import X.C289910BHu;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.karaokestation.viewmodel.CommonOrderSongViewModel;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.EmojiCustomizedRandomResource;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.utils.panel.MultiLinkLynxEmojiPanelActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes51.dex */
public class ALambdaS0S1300100_5 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l1;
    public Object l2;
    public Object l3;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1300100_5 aLambdaS0S1300100_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Map<String, Boolean> map = ((CommonOrderSongViewModel) aLambdaS0S1300100_5.l3).d;
        String str = aLambdaS0S1300100_5.s0;
        Boolean bool = Boolean.FALSE;
        map.put(str, bool);
        ((CommonOrderSongViewModel) aLambdaS0S1300100_5.l3).a.LIZIZ(false, it, (C270860Acj) aLambdaS0S1300100_5.l2, aLambdaS0S1300100_5.j4);
        Function1 function1 = (Function1) aLambdaS0S1300100_5.l1;
        if (function1 != null) {
            function1.invoke(bool);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1300100_5 aLambdaS0S1300100_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Map<String, Boolean> map = ((CommonOrderSongViewModel) aLambdaS0S1300100_5.l3).d;
        String str = aLambdaS0S1300100_5.s0;
        Boolean bool = Boolean.FALSE;
        map.put(str, bool);
        ((CommonOrderSongViewModel) aLambdaS0S1300100_5.l3).a.LIZIZ(false, it, (C270860Acj) aLambdaS0S1300100_5.l2, aLambdaS0S1300100_5.j4);
        Function1 function1 = (Function1) aLambdaS0S1300100_5.l1;
        if (function1 != null) {
            function1.invoke(bool);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S1300100_5 aLambdaS0S1300100_5, Object obj) throws JSONException {
        String strLJJIII;
        PluginProperty<Map<Long, Integer>> pluginProperty;
        Map<Long, Integer> mapLIZ;
        Integer num;
        C12M5 c12m5 = (C12M5) obj;
        int iIntValue = 0;
        MultiLinkLynxEmojiPanelActionHandler.h = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji = (TalkRoomBaseDynamicEmoji) aLambdaS0S1300100_5.l3;
        long j = talkRoomBaseDynamicEmoji.emojiId;
        int i = talkRoomBaseDynamicEmoji.emojiType;
        long j2 = aLambdaS0S1300100_5.j4;
        String str = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLJL(i, j, j2, str);
        MultiLinkLynxEmojiPanelActionHandler.a.LJIIIZ((DataCenter) aLambdaS0S1300100_5.l2, (C0A2M) c12m5.LIZJ);
        EmojiCustomizedRandomResource customizedRandomResource = ((TalkRoomBaseDynamicEmoji) aLambdaS0S1300100_5.l3).getCustomizedRandomResource();
        if (customizedRandomResource != null) {
            Ref.LongRef longRef = (Ref.LongRef) aLambdaS0S1300100_5.l1;
            TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji2 = (TalkRoomBaseDynamicEmoji) aLambdaS0S1300100_5.l3;
            if (customizedRandomResource.isRandomEmoji()) {
                if (customizedRandomResource.getStatus() != 1) {
                    int type = customizedRandomResource.getType();
                    if (type != 1) {
                        if (type != 2) {
                            strLJJIII = "";
                            if ((!TextUtils.isEmpty(strLJJIII)) && ((num = (mapLIZ = (pluginProperty = C0C07.LLJJJJLIIL).LIZ()).get(Long.valueOf(talkRoomBaseDynamicEmoji2.emojiId))) == null || (iIntValue = num.intValue()) < 3)) {
                                ToastUtil.centerToast(strLJJIII);
                                Intrinsics.checkNotNull(mapLIZ);
                                mapLIZ.put(Long.valueOf(talkRoomBaseDynamicEmoji2.emojiId), Integer.valueOf(iIntValue + 1));
                                C289910BHu.LJ(pluginProperty, mapLIZ);
                            }
                        } else {
                            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11902d);
                        }
                    } else {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11902e);
                    }
                    if (strLJJIII != null) {
                        if (!TextUtils.isEmpty(strLJJIII)) {
                            ToastUtil.centerToast(strLJJIII);
                            Intrinsics.checkNotNull(mapLIZ);
                            mapLIZ.put(Long.valueOf(talkRoomBaseDynamicEmoji2.emojiId), Integer.valueOf(iIntValue + 1));
                            C289910BHu.LJ(pluginProperty, mapLIZ);
                        }
                    }
                } else if (longRef.element == 1) {
                    ToastUtil.centerToast("已公开，所有人可见");
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1300100_5(TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji, long j, DataCenter dataCenter, String str, Ref.LongRef longRef, int i) {
        super(1);
        this.$t = i;
        this.l3 = talkRoomBaseDynamicEmoji;
        this.j4 = j;
        this.l2 = dataCenter;
        this.s0 = str;
        this.l1 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x000b: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S1300100_5) (LINE:100925451) kotlin.jvm.internal.ALambdaS0S1300100_5.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS0S1300100_5(CommonOrderSongViewModel commonOrderSongViewModel, CommonOrderSongViewModel commonOrderSongViewModel2, String str, C270860Acj c270860Acj, long j, Function1<? super Boolean, Unit> function1) {
        Object obj;
        super(1);
        this.$t = function1;
        this.l3 = commonOrderSongViewModel;
        this.s0 = commonOrderSongViewModel2;
        this.l2 = str;
        this.j4 = c270860Acj;
        this.l1 = obj;
    }
}
