package com.ss.android.ugc.aweme.appointment.extend;

import X.C14H2;
import X.C20273214Ed;
import X.C20841816aL;
import X.C2125008Eb;
import X.C946510ad4;
import X.InterfaceC1659530tB6;
import Y.AConsumerS127S0100000_40;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.appointment.extend.FeedLiveBottomAnnouncePresenter;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.TriggerStrategy;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.view.FeedBottomBtnTemplateView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.api.LiveNotice;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.BtnData;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import com.ss.ugc.aweme.CommonBtnInfoStruct;
import com.ss.ugc.aweme.CommonBtnStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class FeedLiveBottomAnnouncePresenter extends FeedBottomBtnTemplatePresenter {
    public static final Lazy<ArrayList<Long>> F = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(142));
    public String A;
    public final Lazy B;
    public String C;
    public final Lazy D;
    public Disposable E;

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
    public final void LJJJJLL() {
        super.LJJJJLL();
        LJJLIIJ(false);
    }

    public final Keva LJJLIIIJILLIZJL() {
        return (Keva) this.B.getValue();
    }

    public final boolean LJJLIIIJLLLLLLLZ() {
        if (LJJLI() == 2) {
            return true;
        }
        return false;
    }

    public final long LJJLI() {
        CommonBtnStruct commonBtnStruct;
        List<CommonBtnInfoStruct> list;
        Object next;
        CommonBtnBasicInfoStruct commonBtnBasicInfoStruct;
        List<BtnData> list2;
        Object next2;
        String str;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String str2 = null;
        if (awemeLJJIJLIJ != null && (commonBtnStruct = awemeLJJIJLIJ.commonButton) != null && (list = commonBtnStruct.buttonList) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    CommonBtnBasicInfoStruct commonBtnBasicInfoStruct2 = ((CommonBtnInfoStruct) next).basicInfo;
                    if (commonBtnBasicInfoStruct2 != null) {
                        str = commonBtnBasicInfoStruct2.btnName;
                    } else {
                        str = null;
                    }
                    if (C14H2.LIZ(str, "live_appointment_btn")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            CommonBtnInfoStruct commonBtnInfoStruct = (CommonBtnInfoStruct) next;
            if (commonBtnInfoStruct != null && (commonBtnBasicInfoStruct = commonBtnInfoStruct.basicInfo) != null && (list2 = commonBtnBasicInfoStruct.btnDatas) != null) {
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (C14H2.LIZ(((BtnData) next2).key, "type")) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                BtnData btnData = (BtnData) next2;
                if (btnData != null) {
                    str2 = btnData.value;
                }
            }
        }
        if (C14H2.LIZ(str2, ProfileManager.VERSION)) {
            return 1L;
        }
        if (C14H2.LIZ(str2, "2")) {
            return 2L;
        }
        return 0L;
    }

    public final String LJJLIIIIJ() {
        CommonBtnStruct commonBtnStruct;
        List<CommonBtnInfoStruct> list;
        Object next;
        CommonBtnBasicInfoStruct commonBtnBasicInfoStruct;
        List<BtnData> list2;
        Object next2;
        String str;
        String str2;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (commonBtnStruct = awemeLJJIJLIJ.commonButton) != null && (list = commonBtnStruct.buttonList) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    CommonBtnBasicInfoStruct commonBtnBasicInfoStruct2 = ((CommonBtnInfoStruct) next).basicInfo;
                    if (commonBtnBasicInfoStruct2 != null) {
                        str2 = commonBtnBasicInfoStruct2.btnName;
                    } else {
                        str2 = null;
                    }
                    if (C14H2.LIZ(str2, "live_appointment_btn")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            CommonBtnInfoStruct commonBtnInfoStruct = (CommonBtnInfoStruct) next;
            if (commonBtnInfoStruct != null && (commonBtnBasicInfoStruct = commonBtnInfoStruct.basicInfo) != null && (list2 = commonBtnBasicInfoStruct.btnDatas) != null) {
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (C14H2.LIZ(((BtnData) next2).key, "appointment_id")) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                BtnData btnData = (BtnData) next2;
                if (btnData != null && (str = btnData.value) != null) {
                    return str;
                }
            }
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Long LJJLIIIJJI() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.LJJIJLIJ()
            r5 = 0
            if (r0 == 0) goto L68
            com.ss.ugc.aweme.CommonBtnStruct r0 = r0.commonButton
        L9:
            if (r0 == 0) goto L66
            java.util.List<com.ss.ugc.aweme.CommonBtnInfoStruct> r0 = r0.buttonList
            if (r0 == 0) goto L66
            java.util.Iterator r3 = r0.iterator()
        L13:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L64
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.ugc.aweme.CommonBtnInfoStruct r0 = (com.ss.ugc.aweme.CommonBtnInfoStruct) r0
            com.ss.ugc.aweme.CommonBtnBasicInfoStruct r0 = r0.basicInfo
            if (r0 == 0) goto L62
            java.lang.String r1 = r0.btnName
        L26:
            java.lang.String r0 = "live_appointment_btn"
            boolean r0 = X.C14H2.LIZ(r1, r0)
            if (r0 == 0) goto L13
        L2e:
            com.ss.ugc.aweme.CommonBtnInfoStruct r2 = (com.ss.ugc.aweme.CommonBtnInfoStruct) r2
        L30:
            if (r2 == 0) goto L60
            com.ss.ugc.aweme.CommonBtnBasicInfoStruct r0 = r2.basicInfo
            if (r0 == 0) goto L60
            java.util.List<com.ss.ugc.aweme.BtnData> r0 = r0.btnDatas
            if (r0 == 0) goto L60
            java.util.Iterator r3 = r0.iterator()
        L3e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L5e
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.ugc.aweme.BtnData r0 = (com.ss.ugc.aweme.BtnData) r0
            java.lang.String r1 = r0.key
            java.lang.String r0 = "last_start_time"
            boolean r0 = X.C14H2.LIZ(r1, r0)
            if (r0 == 0) goto L3e
        L55:
            com.ss.ugc.aweme.BtnData r2 = (com.ss.ugc.aweme.BtnData) r2
            if (r2 == 0) goto L60
            java.lang.String r0 = r2.value
        L5b:
            if (r0 == 0) goto L7f
            goto L6a
        L5e:
            r2 = r5
            goto L55
        L60:
            r0 = r5
            goto L5b
        L62:
            r1 = r5
            goto L26
        L64:
            r2 = r5
            goto L2e
        L66:
            r2 = r5
            goto L30
        L68:
            r0 = r5
            goto L9
        L6a:
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L73
            java.lang.Long r5 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L73
            return r5
        L73:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.app11.ext4.fee95"
            java.lang.String r2 = "glasstti"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L7f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.appointment.extend.FeedLiveBottomAnnouncePresenter.LJJLIIIJJI():java.lang.Long");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Long LJJLIIIJJIZ() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.LJJIJLIJ()
            r5 = 0
            if (r0 == 0) goto L68
            com.ss.ugc.aweme.CommonBtnStruct r0 = r0.commonButton
        L9:
            if (r0 == 0) goto L66
            java.util.List<com.ss.ugc.aweme.CommonBtnInfoStruct> r0 = r0.buttonList
            if (r0 == 0) goto L66
            java.util.Iterator r3 = r0.iterator()
        L13:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L64
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.ugc.aweme.CommonBtnInfoStruct r0 = (com.ss.ugc.aweme.CommonBtnInfoStruct) r0
            com.ss.ugc.aweme.CommonBtnBasicInfoStruct r0 = r0.basicInfo
            if (r0 == 0) goto L62
            java.lang.String r1 = r0.btnName
        L26:
            java.lang.String r0 = "live_appointment_btn"
            boolean r0 = X.C14H2.LIZ(r1, r0)
            if (r0 == 0) goto L13
        L2e:
            com.ss.ugc.aweme.CommonBtnInfoStruct r2 = (com.ss.ugc.aweme.CommonBtnInfoStruct) r2
        L30:
            if (r2 == 0) goto L60
            com.ss.ugc.aweme.CommonBtnBasicInfoStruct r0 = r2.basicInfo
            if (r0 == 0) goto L60
            java.util.List<com.ss.ugc.aweme.BtnData> r0 = r0.btnDatas
            if (r0 == 0) goto L60
            java.util.Iterator r3 = r0.iterator()
        L3e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L5e
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.ugc.aweme.BtnData r0 = (com.ss.ugc.aweme.BtnData) r0
            java.lang.String r1 = r0.key
            java.lang.String r0 = "live_start_time"
            boolean r0 = X.C14H2.LIZ(r1, r0)
            if (r0 == 0) goto L3e
        L55:
            com.ss.ugc.aweme.BtnData r2 = (com.ss.ugc.aweme.BtnData) r2
            if (r2 == 0) goto L60
            java.lang.String r0 = r2.value
        L5b:
            if (r0 == 0) goto L7f
            goto L6a
        L5e:
            r2 = r5
            goto L55
        L60:
            r0 = r5
            goto L5b
        L62:
            r1 = r5
            goto L26
        L64:
            r2 = r5
            goto L2e
        L66:
            r2 = r5
            goto L30
        L68:
            r0 = r5
            goto L9
        L6a:
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L73
            java.lang.Long r5 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L73
            return r5
        L73:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.app11.ext4.fee95"
            java.lang.String r2 = "glivstti"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L7f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.appointment.extend.FeedLiveBottomAnnouncePresenter.LJJLIIIJJIZ():java.lang.Long");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        String aid;
        String aid2;
        super.LJJIJL();
        if (!LJJLIIIJLLLLLLLZ() || C2125008Eb.LIZ(LJJIJLIJ())) {
            return;
        }
        int i = LJJLIIIJILLIZJL().getInt("FEED_LIVE_RESERVE_BOTTOM_MODULE_NOT_CLICK", 0);
        Set<String> stringSet = LJJLIIIJILLIZJL().getStringSet("FEED_LIVE_RESERVE_BOTTOM_MODULE_NOT_CLICK_AWEME", SetsKt__SetsKt.emptySet());
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        if (!stringSet.contains(aid) && this.q.isShowing()) {
            int i2 = i + 1;
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            if (awemeLJJIJLIJ2 == null || (aid2 = awemeLJJIJLIJ2.getAid()) == null) {
                aid2 = "";
            }
            stringSet.add(aid2);
            LJJLIIIJILLIZJL().storeStringSet("FEED_LIVE_RESERVE_BOTTOM_MODULE_NOT_CLICK_AWEME", stringSet);
            if (i2 == ((Number) this.D.getValue()).intValue()) {
                LJJLIIIJILLIZJL().storeInt("FEED_LIVE_RESERVE_BOTTOM_MODULE_NOT_CLICK", 0);
                LJJLIIIJILLIZJL().storeLong("FEED_LIVE_RESERVE_BOTTOM_MODULE_DONT_SHOW", System.currentTimeMillis());
                LJJLIIIJILLIZJL().storeStringSet("FEED_LIVE_RESERVE_BOTTOM_MODULE_NOT_CLICK_AWEME", SetsKt__SetsKt.emptySet());
                return;
            }
            LJJLIIIJILLIZJL().storeInt("FEED_LIVE_RESERVE_BOTTOM_MODULE_NOT_CLICK", i2);
        }
    }

    public final Boolean LJJL() {
        String str;
        Context contextP;
        String nickname;
        User author;
        User author2;
        Long lLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (lLJJLIIIJJIZ != null) {
            long jLongValue = lLJJLIIIJJIZ.longValue();
            long jLJJLI = LJJLI();
            if (jLJJLI == 1) {
                str = "video_button_appoint";
            } else if (jLJJLI == 2) {
                str = "video_button_auto";
            } else {
                str = "";
            }
            C20841816aL c20841816aLLLD = LiveOuterService.LLLLLLIL().LLD();
            InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
            String uid = null;
            if (interfaceC1659530tB6 != null) {
                contextP = interfaceC1659530tB6.getContextP();
            } else {
                contextP = null;
            }
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ == null || (author2 = awemeLJJIJLIJ.getAuthor()) == null || (nickname = author2.getNickname()) == null) {
                nickname = "用户";
            }
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null && (author = awemeLJJIJLIJ2.getAuthor()) != null) {
                uid = author.getUid();
            }
            return Boolean.valueOf(c20841816aLLLD.LIZ(contextP, jLongValue, String.valueOf(uid), nickname, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from_merge", this.C), TuplesKt.to("enter_method", str), TuplesKt.to("appointment_id", LJJLIIIIJ()))));
        }
        return Boolean.FALSE;
    }

    public final void LJJLIIIJLJLI() throws NumberFormatException {
        long jLongValue;
        long j;
        String aid;
        User author;
        String uid;
        long j2;
        long jLongValue2;
        String aid2;
        Long lSafeToLong;
        User author2;
        String uid2;
        long j3;
        User author3;
        String uid3;
        long jLongValue3 = 0;
        if (LJJLIIIJLLLLLLLZ()) {
            if (C2125008Eb.LIZ(LJJIJLIJ())) {
                if (this.E == null) {
                    LiveNotice.LIZ.getClass();
                    LiveNotice liveNoticeLIZIZ = C946510ad4.LIZIZ();
                    Aweme awemeLJJIJLIJ = LJJIJLIJ();
                    if (awemeLJJIJLIJ != null && (author3 = awemeLJJIJLIJ.getAuthor()) != null && (uid3 = author3.getUid()) != null) {
                        j3 = Long.parseLong(uid3);
                    } else {
                        j3 = 0;
                    }
                    Long lLJJLIIIJJI = LJJLIIIJJI();
                    if (lLJJLIIIJJI != null) {
                        jLongValue3 = lLJJLIIIJJI.longValue();
                    }
                    this.E = liveNoticeLIZIZ.checkNoTimeReserveNums(j3, jLongValue3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 26), 12), new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 27), 12));
                }
            } else if (this.E == null) {
                LiveNotice.LIZ.getClass();
                LiveNotice liveNoticeLIZIZ2 = C946510ad4.LIZIZ();
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                if (awemeLJJIJLIJ2 != null && (author2 = awemeLJJIJLIJ2.getAuthor()) != null && (uid2 = author2.getUid()) != null) {
                    j2 = Long.parseLong(uid2);
                } else {
                    j2 = 0;
                }
                Long lLJJLIIIJJI2 = LJJLIIIJJI();
                if (lLJJLIIIJJI2 != null) {
                    jLongValue2 = lLJJLIIIJJI2.longValue();
                } else {
                    jLongValue2 = 0;
                }
                Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
                if (awemeLJJIJLIJ3 != null && (aid2 = awemeLJJIJLIJ3.getAid()) != null && (lSafeToLong = ExtKt.safeToLong(aid2)) != null) {
                    jLongValue3 = lSafeToLong.longValue();
                }
                this.E = liveNoticeLIZIZ2.subscribeNoTime(j2, jLongValue2, jLongValue3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 28), 12), new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 29), 12));
            }
            LJJLIIJ(true);
            return;
        }
        if (LJJLI() != 1) {
            return;
        }
        if (this.E == null) {
            LiveNotice.LIZ.getClass();
            LiveNotice liveNoticeLIZ = C946510ad4.LIZ();
            Long lLJJLIIIJJIZ = LJJLIIIJJIZ();
            if (lLJJLIIIJJIZ != null) {
                jLongValue = lLJJLIIIJJIZ.longValue();
            } else {
                jLongValue = 0;
            }
            Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
            if (awemeLJJIJLIJ4 != null && (author = awemeLJJIJLIJ4.getAuthor()) != null && (uid = author.getUid()) != null) {
                j = Long.parseLong(uid);
            } else {
                j = 0;
            }
            Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
            if (awemeLJJIJLIJ5 != null && (aid = awemeLJJIJLIJ5.getAid()) != null) {
                jLongValue3 = Long.parseLong(aid);
            }
            this.E = liveNoticeLIZ.subscribeWhthParams(11, jLongValue, j, 0, jLongValue3, MapsKt__MapsKt.hashMapOf(TuplesKt.to("appointment_id", LJJLIIIIJ()))).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 30), 12), new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 31), 12));
        }
        LJJLIIJ(true);
    }

    public final void LJJLIL(String str) {
        FeedBottomBtnTemplateView feedBottomBtnTemplateView;
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            View view = getView();
            if ((view instanceof FeedBottomBtnTemplateView) && (feedBottomBtnTemplateView = (FeedBottomBtnTemplateView) view) != null) {
                feedBottomBtnTemplateView.setSingleBtnText(str);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedLiveBottomAnnouncePresenter(IFeedBottomBtnAbility ability) {
        super(ability);
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.A = "";
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(143));
        this.C = "";
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(128));
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
    public final void LJJJZ(TriggerStrategy triggerStrategy) {
        Aweme awemeLJJIJLIJ;
        Intrinsics.checkNotNullParameter(triggerStrategy, "triggerStrategy");
        if (ABManager.getInstance().getBooleanValue(true, "live_appointment_guide_migrate_notshow_opt", 31744, true) && (awemeLJJIJLIJ = LJJIJLIJ()) != null && Intrinsics.areEqual(awemeLJJIJLIJ.hasSubscribe, Boolean.TRUE)) {
            return;
        }
        super.LJJJZ(triggerStrategy);
    }

    public final String LJJLIIIJ(Long l) {
        if (l != null) {
            l.longValue();
            if (l.longValue() < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                return l.toString();
            }
            StringBuilder sb = StringBuilderCache.get();
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(l.longValue() / 10000.0f)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            sb.append(" 万");
            return StringBuilderCache.release(sb);
        }
        return "0";
    }

    public final void LJJLIIJ(boolean z) {
        String str;
        String str2;
        String uid;
        String uid2;
        String aid;
        String str3;
        CommonBtnStruct commonBtnStruct;
        List<CommonBtnInfoStruct> list;
        Object next;
        CommonBtnBasicInfoStruct commonBtnBasicInfoStruct;
        List<BtnData> list2;
        Object next2;
        String str4;
        User author;
        User author2;
        if (z) {
            str = "livesdk_live_announce_card_click";
        } else {
            str = "livesdk_live_announce_card_show";
        }
        long jLJJLI = LJJLI();
        if (jLJJLI == 1) {
            str2 = "video_button_appoint";
        } else if (jLJJLI == 2) {
            str2 = "video_button_auto";
        } else {
            str2 = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String str5 = null;
        if (awemeLJJIJLIJ != null && (author2 = awemeLJJIJLIJ.getAuthor()) != null) {
            uid = author2.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (author = awemeLJJIJLIJ2.getAuthor()) != null) {
            uid2 = author.getUid();
        } else {
            uid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", uid2);
        eventMapBuilderNewBuilder.appendParam("is_anchor", C2125008Eb.LIZ(LJJIJLIJ()) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.C);
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", this.C);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null) {
            aid = awemeLJJIJLIJ3.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("video_id", aid);
        eventMapBuilderNewBuilder.appendParam("announce_type", "single");
        eventMapBuilderNewBuilder.appendParam("appointment_id", LJJLIIIIJ());
        Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
        if (awemeLJJIJLIJ4 != null && (commonBtnStruct = awemeLJJIJLIJ4.commonButton) != null && (list = commonBtnStruct.buttonList) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    CommonBtnBasicInfoStruct commonBtnBasicInfoStruct2 = ((CommonBtnInfoStruct) next).basicInfo;
                    if (commonBtnBasicInfoStruct2 != null) {
                        str4 = commonBtnBasicInfoStruct2.btnName;
                    } else {
                        str4 = null;
                    }
                    if (C14H2.LIZ(str4, "live_appointment_btn")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            CommonBtnInfoStruct commonBtnInfoStruct = (CommonBtnInfoStruct) next;
            if (commonBtnInfoStruct != null && (commonBtnBasicInfoStruct = commonBtnInfoStruct.basicInfo) != null && (list2 = commonBtnBasicInfoStruct.btnDatas) != null) {
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (C14H2.LIZ(((BtnData) next2).key, "status")) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                BtnData btnData = (BtnData) next2;
                if (btnData != null) {
                    str5 = btnData.value;
                }
            }
        }
        if (C14H2.LIZ(str5, ProfileManager.VERSION)) {
            str3 = "booking";
        } else {
            C14H2.LIZ(str5, "0");
            str3 = "not_booking";
        }
        eventMapBuilderNewBuilder.appendParam("booking_status", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.appointment.extend.FeedLiveBottomAnnouncePresenter", "com.ss.android.ugc.aweme.appointment.extend.FeedLiveBottomAnnouncePresenter", "mobLiveReserve", "(Z)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        if (qModel instanceof VideoItemParams) {
            String eventType = ((VideoItemParams) qModel).getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            this.C = eventType;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJJJIL(view, qModel);
        if (qModel instanceof VideoItemParams) {
            String eventType = ((VideoItemParams) qModel).getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            this.C = eventType;
        }
        FamiliarFeedCommonExtensionsKt.LIZJ(new Runnable() { // from class: X.14Gy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                boolean z;
                InterfaceC1659530tB6 interfaceC1659530tB6;
                Activity activityP;
                Aweme awemeLJJIJLIJ;
                Resources resources;
                String strRelease;
                Activity activityP2;
                Aweme awemeLJJIJLIJ2;
                Resources resources2;
                FeedLiveBottomAnnouncePresenter feedLiveBottomAnnouncePresenter = this.a;
                if (feedLiveBottomAnnouncePresenter.LJJLI() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                String string = null;
                Long lValueOf = null;
                string = null;
                string = null;
                string = null;
                String string2 = null;
                Long lValueOf2 = null;
                string = null;
                String string3 = null;
                string = null;
                string = null;
                if (z) {
                    Long lLJJLIIIJJIZ = feedLiveBottomAnnouncePresenter.LJJLIIIJJIZ();
                    if (lLJJLIIIJJIZ != null) {
                        long jLongValue = lLJJLIIIJJIZ.longValue() * 1000;
                        StringBuilder sb = StringBuilderCache.get();
                        Long lValueOf3 = Long.valueOf(jLongValue);
                        if (lValueOf3 == null) {
                            strRelease = "";
                        } else {
                            GregorianCalendar gregorianCalendar = new GregorianCalendar();
                            gregorianCalendar.setTimeInMillis(lValueOf3.longValue());
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(gregorianCalendar.get(2) + 1);
                            sb2.append((char) 26376);
                            sb2.append(gregorianCalendar.get(5));
                            sb2.append((char) 26085);
                            strRelease = StringBuilderCache.release(sb2);
                        }
                        sb.append(strRelease);
                        sb.append(' ');
                        sb.append(C2527809of.LIZ(Long.valueOf(jLongValue)));
                        feedLiveBottomAnnouncePresenter.A = StringBuilderCache.release(sb);
                        if (C2125008Eb.LIZ(feedLiveBottomAnnouncePresenter.LJJIJLIJ()) && (awemeLJJIJLIJ2 = feedLiveBottomAnnouncePresenter.LJJIJLIJ()) != null && awemeLJJIJLIJ2.liveAppointmentReserveNums > 0) {
                            Context contextP = feedLiveBottomAnnouncePresenter.LJJIZ().mFeedContext.getContextP();
                            if (contextP != null && (resources2 = contextP.getResources()) != null) {
                                Object[] objArr = new Object[1];
                                Aweme awemeLJJIJLIJ3 = feedLiveBottomAnnouncePresenter.LJJIJLIJ();
                                if (awemeLJJIJLIJ3 != null) {
                                    lValueOf = Long.valueOf(awemeLJJIJLIJ3.liveAppointmentReserveNums);
                                }
                                objArr[0] = feedLiveBottomAnnouncePresenter.LJJLIIIJ(lValueOf);
                                string2 = resources2.getString(R.string.__res_0x7f111c74, objArr);
                            }
                        } else {
                            InterfaceC1659530tB6 interfaceC1659530tB62 = feedLiveBottomAnnouncePresenter.LJJIZ().mFeedContext;
                            if (interfaceC1659530tB62 != null && (activityP2 = interfaceC1659530tB62.getActivityP()) != null) {
                                string2 = activityP2.getString(R.string.__res_0x7f111bfa);
                            }
                        }
                        feedLiveBottomAnnouncePresenter.LJJLIL(feedLiveBottomAnnouncePresenter.A + " | " + string2);
                        return;
                    }
                    return;
                }
                if (!feedLiveBottomAnnouncePresenter.LJJLIIIJLLLLLLLZ()) {
                    return;
                }
                if (C2125008Eb.LIZ(feedLiveBottomAnnouncePresenter.LJJIJLIJ()) && (awemeLJJIJLIJ = feedLiveBottomAnnouncePresenter.LJJIJLIJ()) != null && awemeLJJIJLIJ.liveAppointmentReserveNums > 0) {
                    Context contextP2 = feedLiveBottomAnnouncePresenter.LJJIZ().mFeedContext.getContextP();
                    if (contextP2 != null && (resources = contextP2.getResources()) != null) {
                        Object[] objArr2 = new Object[1];
                        Aweme awemeLJJIJLIJ4 = feedLiveBottomAnnouncePresenter.LJJIJLIJ();
                        if (awemeLJJIJLIJ4 != null) {
                            lValueOf2 = Long.valueOf(awemeLJJIJLIJ4.liveAppointmentReserveNums);
                        }
                        objArr2[0] = lValueOf2;
                        string3 = resources.getString(R.string.__res_0x7f111c76, objArr2);
                    }
                    feedLiveBottomAnnouncePresenter.LJJLIL(string3);
                    return;
                }
                VideoItemParams videoItemParamsLJJIZ = feedLiveBottomAnnouncePresenter.LJJIZ();
                if (videoItemParamsLJJIZ != null && (interfaceC1659530tB6 = videoItemParamsLJJIZ.mFeedContext) != null && (activityP = interfaceC1659530tB6.getActivityP()) != null) {
                    string = activityP.getString(R.string.__res_0x7f111bfb);
                }
                feedLiveBottomAnnouncePresenter.LJJLIL(string);
            }
        }, 100L);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
    public final void LJJJJLI(View view, C20273214Ed config) throws NumberFormatException {
        boolean z;
        Context contextP;
        Context contextP2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (LJJLI() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (!AccountProxyService.userService().isLogin()) {
                InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
                if (interfaceC1659530tB6 != null) {
                    contextP2 = interfaceC1659530tB6.getContextP();
                } else {
                    contextP2 = null;
                }
                AccountProxyService.showLogin(contextP2, this.C, "video_button_appoint", null, new AccountProxyService.OnLoginCallback() { // from class: X.14Gz
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() throws NumberFormatException {
                        this.a.LJJLIIIJLJLI();
                    }
                });
                return;
            }
            LJJLIIIJLJLI();
            return;
        }
        if (LJJLIIIJLLLLLLLZ()) {
            LJJLIIIJILLIZJL().storeInt("FEED_LIVE_RESERVE_BOTTOM_MODULE_NOT_CLICK", 0);
            if (!AccountProxyService.userService().isLogin()) {
                InterfaceC1659530tB6 interfaceC1659530tB62 = LJJIZ().mFeedContext;
                if (interfaceC1659530tB62 != null) {
                    contextP = interfaceC1659530tB62.getContextP();
                } else {
                    contextP = null;
                }
                AccountProxyService.showLogin(contextP, this.C, "video_button_auto", null, new AccountProxyService.OnLoginCallback() { // from class: X.14H0
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() throws NumberFormatException {
                        this.a.LJJLIIIJLJLI();
                    }
                });
                return;
            }
            LJJLIIIJLJLI();
        }
    }
}
