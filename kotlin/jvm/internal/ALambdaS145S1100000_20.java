package kotlin.jvm.internal;

import X.C0X8N;
import X.C0XL1;
import X.C1278404sd;
import X.C1791600wc7;
import X.C1AS3;
import X.C1BQX;
import X.C2059407vJ;
import X.C829180WXx;
import X.C829390WYs;
import X.C842950WvK;
import X.C844240WxP;
import X.C853800XUp;
import X.C985103mQ;
import X.InterfaceC1909320zfz;
import X.InterfaceC835660WjZ;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultLessonComponentBinder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.danmaku.blocking.ModifyType;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuBlockingWordsListPortraitPanel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.following.group.CreateFollowingGroupResponse;
import com.ss.android.ugc.aweme.following.group.FollowGroup;
import com.ss.android.ugc.aweme.following.group.groupDialog.GroupAdapter;
import com.ss.android.ugc.aweme.following.group.groupDialog.ProfileAddGroupDialog;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.reservation.OneReservationDialog;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes14.dex */
public class ALambdaS145S1100000_20 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S1100000_20(String str, DefaultLessonComponentBinder defaultLessonComponentBinder, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = defaultLessonComponentBinder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S1100000_20(String str, ProfileAddGroupDialog profileAddGroupDialog, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = profileAddGroupDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS145S1100000_20 aLambdaS145S1100000_20, Object obj) {
        final Map result = (Map) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        IBulletContainer iBulletContainer = (IBulletContainer) aLambdaS145S1100000_20.l1;
        if (iBulletContainer != null) {
            final String str = aLambdaS145S1100000_20.s0;
            iBulletContainer.onEvent(new IEvent() { // from class: X.0WFJ
                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return str;
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return result;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS145S1100000_20 aLambdaS145S1100000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textView = (TextView) it;
        textView.setText(aLambdaS145S1100000_20.s0);
        C829390WYs.LIZ(textView, ((DefaultLessonComponentBinder) aLambdaS145S1100000_20.l1).LIZ.getPlayState().isSelected());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS145S1100000_20 aLambdaS145S1100000_20, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("business: ");
        sb.append((ProfileDotBusiness) aLambdaS145S1100000_20.l1);
        sb.append(", componentId: ");
        sb.append(aLambdaS145S1100000_20.s0);
        sb.append(", result: ");
        sb.append(iIntValue);
        C853800XUp.LIZIZ("my_tab", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS145S1100000_20 aLambdaS145S1100000_20, Object obj) {
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("un parcelled failed. data:");
        sb.append(aLambdaS145S1100000_20.s0);
        c1bqx.LIZIZ("HomeSideBarPlayletViewModel", StringBuilderCache.release(sb), (Throwable) obj);
        ((Function1) aLambdaS145S1100000_20.l1).invoke(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS145S1100000_20 aLambdaS145S1100000_20, Object obj) {
        String deleteWord = (String) obj;
        Intrinsics.checkNotNullParameter(deleteWord, "deleteWord");
        ((DanmakuBlockingWordsListPortraitPanel) aLambdaS145S1100000_20.l1).getDanConfigAdapter().LIZLLL(new C0X8N(ModifyType.DELETE, null, deleteWord, 2));
        ((DanmakuBlockingWordsListPortraitPanel) aLambdaS145S1100000_20.l1).processShieldWord();
        DanmakuBlockingWordsListPortraitPanel danmakuBlockingWordsListPortraitPanel = (DanmakuBlockingWordsListPortraitPanel) aLambdaS145S1100000_20.l1;
        Aweme aweme = danmakuBlockingWordsListPortraitPanel.aweme;
        if (aweme != null) {
            C829180WXx.LIZ("delete_danmaku_blocked_word", danmakuBlockingWordsListPortraitPanel.enterFrom, false, aweme, new ALambdaS71S1000000_20(aLambdaS145S1100000_20.s0, 8));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS145S1100000_20 aLambdaS145S1100000_20, Object obj) {
        CreateFollowingGroupResponse createFollowingGroupResponse = (CreateFollowingGroupResponse) obj;
        if (createFollowingGroupResponse.getStatusCode() == 0) {
            C985103mQ.LIZ.LJJ(new C0XL1(0, createFollowingGroupResponse.getGroupId(), aLambdaS145S1100000_20.s0));
        } else {
            DmtToast.makeNeutralToast((Context) aLambdaS145S1100000_20.l1, createFollowingGroupResponse.getStatusMsg(), 1).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS145S1100000_20 aLambdaS145S1100000_20, Object obj) {
        DuxButton duxButton = ((OneReservationDialog) aLambdaS145S1100000_20.l1).confirmBtn;
        if (duxButton != null) {
            duxButton.endLoading();
        }
        OneReservationDialog oneReservationDialog = (OneReservationDialog) aLambdaS145S1100000_20.l1;
        oneReservationDialog.closeFlag = 2;
        oneReservationDialog.dismiss();
        ((OneReservationDialog) aLambdaS145S1100000_20.l1).postEventToJs(aLambdaS145S1100000_20.s0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS145S1100000_20 aLambdaS145S1100000_20, Object obj) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        InterfaceC835660WjZ shapeDrawable = (InterfaceC835660WjZ) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        char[] charArray = aLambdaS145S1100000_20.s0.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        if (charArray.length != 0 && charArray[0] == '#') {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(aLambdaS145S1100000_20.s0);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aLambdaS145S1100000_20.l1).getResources(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(((Context) aLambdaS145S1100000_20.l1).getResources(), aLambdaS145S1100000_20.s0, "color", ((Context) aLambdaS145S1100000_20.l1).getPackageName()));
        }
        shapeDrawable.setSolidColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS145S1100000_20 aLambdaS145S1100000_20, Object obj) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        InterfaceC1909320zfz shapeDrawable = (InterfaceC1909320zfz) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        char[] charArray = aLambdaS145S1100000_20.s0.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        if (charArray.length != 0 && charArray[0] == '#') {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(aLambdaS145S1100000_20.s0);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aLambdaS145S1100000_20.l1).getResources(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(((Context) aLambdaS145S1100000_20.l1).getResources(), aLambdaS145S1100000_20.s0, "color", ((Context) aLambdaS145S1100000_20.l1).getPackageName()));
        }
        shapeDrawable.setSolidColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS145S1100000_20 aLambdaS145S1100000_20, Object obj) {
        C1791600wc7 result = (C1791600wc7) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LJ()) {
            ((Function1) aLambdaS145S1100000_20.l1).invoke(Boolean.TRUE);
        } else {
            ((Function1) aLambdaS145S1100000_20.l1).invoke(Boolean.FALSE);
            C1AS3 c1as3 = C1AS3.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(aLambdaS145S1100000_20.s0);
            sb.append("] pz verify failed. ");
            sb.append(result.LIZIZ);
            c1as3.LIZ("MPFHomeControllerGuide", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS145S1100000_20 aLambdaS145S1100000_20, Object obj) {
        Object rawResponse;
        BaseResponse baseResponse;
        ApiServerException apiServerException;
        Throwable th = (Throwable) obj;
        String str = null;
        if ((th instanceof ApiServerException) && (apiServerException = (ApiServerException) th) != null) {
            rawResponse = apiServerException.getRawResponse();
        } else {
            rawResponse = null;
        }
        if (rawResponse instanceof BaseResponse) {
            baseResponse = (BaseResponse) rawResponse;
        } else {
            baseResponse = null;
        }
        DuxButton duxButton = ((OneReservationDialog) aLambdaS145S1100000_20.l1).confirmBtn;
        if (duxButton != null) {
            duxButton.endLoading();
        }
        if (baseResponse != null) {
            str = baseResponse.status_msg;
        }
        if (!TextUtils.isEmpty(str)) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context contextRequireContext = ((OneReservationDialog) aLambdaS145S1100000_20.l1).requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, contextRequireContext, str, null, null, 0, false, null, false, 252, null);
        }
        ((OneReservationDialog) aLambdaS145S1100000_20.l1).postEventToJs(aLambdaS145S1100000_20.s0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS145S1100000_20 aLambdaS145S1100000_20, Object obj) {
        CharSequence charSequenceLJJ;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textView = (TextView) it;
        textView.setTextColor(((Number) DefaultLessonComponentBinder.LJIJJLI(((DefaultLessonComponentBinder) aLambdaS145S1100000_20.l1).LIZ.getPlayState(), Integer.valueOf(((DefaultLessonComponentBinder) aLambdaS145S1100000_20.l1).LJIJJ()), Integer.valueOf(C842950WvK.LIZ(0.75f, ((DefaultLessonComponentBinder) aLambdaS145S1100000_20.l1).LJIILLIIL())))).intValue());
        if (C844240WxP.LIZ[((DefaultLessonComponentBinder) aLambdaS145S1100000_20.l1).LIZ.getLessonStatus().getLessonType().ordinal()] == 1) {
            DefaultLessonComponentBinder defaultLessonComponentBinder = (DefaultLessonComponentBinder) aLambdaS145S1100000_20.l1;
            charSequenceLJJ = defaultLessonComponentBinder.LJJ(((Number) DefaultLessonComponentBinder.LJIJJLI(defaultLessonComponentBinder.LIZ.getPlayState(), Integer.valueOf(R.drawable.__res_0x7f08102b), Integer.valueOf(R.drawable.__res_0x7f08102d))).intValue(), aLambdaS145S1100000_20.s0);
        } else {
            charSequenceLJJ = ((DefaultLessonComponentBinder) aLambdaS145S1100000_20.l1).LJJ(0, aLambdaS145S1100000_20.s0);
        }
        textView.setText(charSequenceLJJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS145S1100000_20 aLambdaS145S1100000_20, Object obj) {
        CreateFollowingGroupResponse createFollowingGroupResponse = (CreateFollowingGroupResponse) obj;
        if (createFollowingGroupResponse.getStatusCode() == 0) {
            C985103mQ.LIZ.LJJ(new C0XL1(0, createFollowingGroupResponse.getGroupId(), aLambdaS145S1100000_20.s0));
            GroupAdapter groupAdapter = ((ProfileAddGroupDialog) aLambdaS145S1100000_20.l1).getGroupAdapter();
            C1278404sd c1278404sd = new C1278404sd(new FollowGroup(createFollowingGroupResponse.getGroupId(), aLambdaS145S1100000_20.s0, "", 0, new ArrayList()), true);
            groupAdapter.getClass();
            groupAdapter.b.add(0, c1278404sd);
            groupAdapter.notifyItemInserted(0);
            ((RecyclerView) ((ProfileAddGroupDialog) aLambdaS145S1100000_20.l1).findViewById(R.id.j_e)).scrollToPosition(0);
            ((ProfileAddGroupDialog) aLambdaS145S1100000_20.l1).updateSelectedCount(true, createFollowingGroupResponse.getGroupId());
            if (((ProfileAddGroupDialog) aLambdaS145S1100000_20.l1).getGroupAdapter().b.size() == 1) {
                ((ProfileAddGroupDialog) aLambdaS145S1100000_20.l1).setView(false);
            }
        } else {
            DmtToast.makeNeutralToast(((ProfileAddGroupDialog) aLambdaS145S1100000_20.l1).getContext(), createFollowingGroupResponse.getStatusMsg(), 1).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S1100000_20(OneReservationDialog oneReservationDialog, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = oneReservationDialog;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S1100000_20(DanmakuBlockingWordsListPortraitPanel danmakuBlockingWordsListPortraitPanel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = danmakuBlockingWordsListPortraitPanel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S1100000_20(DefaultLessonComponentBinder defaultLessonComponentBinder, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = defaultLessonComponentBinder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S1100000_20(ProfileDotBusiness profileDotBusiness, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = profileDotBusiness;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS145S1100000_20(Function1 function1, Function1<? super Boolean, Unit> function12, String str) {
        super(1);
        this.$t = str;
        this.l1 = function1;
        this.s0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S1100000_20(IBulletContainer iBulletContainer, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = iBulletContainer;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS145S1100000_20(String str, String str2, Function1<? super C2059407vJ, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S1100000_20(String str, Context context, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = context;
    }
}
