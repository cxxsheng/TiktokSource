package com.ss.android.ugc.incentive_social.sendgold.vm;

import X.AbstractC2184831AVy;
import X.C0LKR;
import X.C0WJ2;
import X.C1079740e5x;
import X.C1139710feg;
import X.C1AWD;
import X.C2184711AVm;
import X.C2184731AVo;
import X.C2184741AVp;
import X.C2184761AVr;
import X.C2184791AVu;
import X.C2184901AWf;
import X.C2184911AWg;
import X.InterfaceC2184951AWk;
import Y.AConsumerS133S0100000_46;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopKey;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.model.LuckyCatRequestException;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.incentive_social.sendgold.SendGoldApi;
import com.ss.android.ugc.incentive_social.sendgold.SendGoldRequest;
import com.ss.android.ugc.incentive_social.sendgold.ui.SendGoldFragment;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS111S0110000_46;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.ALambdaS52S0301000_46;
import kotlin.jvm.internal.ALambdaS5S2110000_46;
import kotlin.jvm.internal.ALambdaS8S3200000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class GoldInteractionBaseViewModel extends ViewModel {
    public Aweme g;
    public final NextLiveData<AbstractC2184831AVy> a = new NextLiveData<>();
    public final NextLiveData<Boolean> b = new NextLiveData<>();
    public final NextLiveData<Long> c = new NextLiveData<>();
    public final NextLiveData<C2184791AVu> d = new NextLiveData<>();
    public String e = "";
    public final List<Disposable> f = new ArrayList();
    public String h = "";
    public String i = "";
    public String j = "";
    public String k = "";

    public void el1(Aweme aweme, C2184761AVr item, String sendUserId, boolean z, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(sendUserId, "sendUserId");
    }

    public void fl1(Aweme aweme, C2184761AVr item, String sendUserId, boolean z, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(sendUserId, "sendUserId");
    }

    public final boolean al1() {
        String uid;
        String authorUid;
        User curUser = AccountProxyService.userService().getCurUser();
        String str = "";
        if (curUser == null || (uid = curUser.getUid()) == null) {
            uid = "";
        }
        Aweme aweme = this.g;
        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
            str = authorUid;
        }
        return TextUtils.equals(uid, str);
    }

    public final String getCurrentUserId() {
        IAccountUserService iAccountUserServiceUserService = AccountService.LIZLLL().userService();
        if (iAccountUserServiceUserService.isLogin() && !TextUtils.isEmpty(iAccountUserServiceUserService.getCurUserId())) {
            String curUserId = iAccountUserServiceUserService.getCurUserId();
            Intrinsics.checkNotNull(curUserId);
            return curUserId;
        }
        return "";
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        if (((ArrayList) this.f).size() > 0) {
            Iterator it = ((ArrayList) this.f).iterator();
            while (it.hasNext()) {
                ((Disposable) it.next()).dispose();
            }
        }
    }

    public final void hl1(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        ((ArrayList) this.f).add(d);
    }

    public final void Zk1(C2184761AVr item, Function1<? super Integer, Unit> function1) {
        String str;
        AwemeLiteStruct liteInfoV2;
        Intrinsics.checkNotNullParameter(item, "item");
        Aweme aweme = this.g;
        if (aweme != null) {
            Intrinsics.checkNotNull(aweme);
            if (aweme.getAid() != null && item.LJFF() != null) {
                this.b.postValue(Boolean.TRUE);
                SendGoldRequest sendGoldRequest = SendGoldApi.LIZ;
                Aweme aweme2 = this.g;
                Intrinsics.checkNotNull(aweme2);
                String aid = aweme2.getAid();
                Intrinsics.checkNotNull(aid);
                Aweme aweme3 = this.g;
                Intrinsics.checkNotNull(aweme3);
                String authorUid = aweme3.getAuthorUid();
                Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
                Aweme aweme4 = this.g;
                Intrinsics.checkNotNull(aweme4);
                String authorUid2 = aweme4.getAuthorUid();
                Intrinsics.checkNotNullExpressionValue(authorUid2, "getAuthorUid(...)");
                String currentUserId = getCurrentUserId();
                Aweme aweme5 = this.g;
                if (aweme5 == null || (liteInfoV2 = aweme5.getLiteInfoV2()) == null || (str = liteInfoV2.taskToken) == null) {
                    str = "";
                }
                Disposable disposableSubscribe = SendGoldApi.LJI(aid, authorUid, authorUid2, currentUserId, str, this instanceof C2184731AVo).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS268S0300000_46(this, (GoldInteractionBaseViewModel) item, (C2184761AVr) function1, (Function1<? super Integer, Unit>) 38), 134), new AConsumerS133S0100000_46((Function1) new ALambdaS268S0300000_46(this, (GoldInteractionBaseViewModel) item, (C2184761AVr) function1, (Function1<? super Integer, Unit>) 39), 134));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                hl1(disposableSubscribe);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d A[PHI: r2
      0x000d: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:7:0x000b, B:5:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void cl1(com.ss.android.ugc.aweme.feed.model.Aweme r7, java.lang.String r8, int r9) {
        /*
            r6 = this;
            java.lang.String r3 = ""
            if (r7 == 0) goto La
            java.lang.String r2 = r7.getAid()
            if (r2 != 0) goto Ld
        La:
            r2 = r3
            if (r7 == 0) goto L14
        Ld:
            java.lang.String r0 = r7.getAuthorUid()
            if (r0 == 0) goto L14
            r3 = r0
        L14:
            boolean r5 = r6 instanceof X.C2184731AVo
            r0 = 1
            r1 = r9
            r4 = r8
            X.C1AWD.LIZ(r0, r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionBaseViewModel.cl1(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, int):void");
    }

    public final void bl1(String aid, String authorId, String token, String coinTabSource) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(coinTabSource, "coinTabSource");
        Yk1(aid, authorId, token, coinTabSource, true);
    }

    public final void Yk1(String aid, String authorId, String str, String str2, boolean z) {
        boolean z2;
        String str3;
        AwemeLiteStruct liteInfoV2;
        String str4;
        String str5 = str;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSendGoldList, isAwemeNull:");
        if (this.g == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        ALog.i("GoldInteractionBaseViewModel", StringBuilderCache.release(sb));
        SendGoldRequest sendGoldRequest = SendGoldApi.LIZ;
        String str6 = "";
        if (!z) {
            str3 = "";
        } else {
            str3 = this.e;
        }
        if (str5 == null) {
            str5 = "";
        }
        String str7 = this.j;
        boolean z3 = this instanceof C2184731AVo;
        Aweme aweme = this.g;
        if (aweme != null && (liteInfoV2 = aweme.getLiteInfoV2()) != null && (str4 = liteInfoV2.socialLibraInfo) != null) {
            str6 = str4;
        }
        Disposable disposableSubscribe = SendGoldApi.LIZJ(aid, authorId, str3, str5, str7, str2, str6, z3).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS5S2110000_46(this, z, aid, authorId, 1), 134), new AConsumerS133S0100000_46((Function1) new ALambdaS111S0110000_46(this, z, 21), 134));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        hl1(disposableSubscribe);
    }

    public final void dl1(final int i, final FragmentActivity fragmentActivity, final C2184761AVr item, C2184711AVm followBtnProxy, final Function1 function1) {
        AwemeLiteStruct liteInfoV2;
        String str;
        Aweme aweme;
        AwemeLiteStruct liteInfoV22;
        String str2;
        String str3;
        String authorUid;
        AwemeLiteStruct liteInfoV23;
        String str4;
        AwemeLiteStruct liteInfoV24;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(followBtnProxy, "followBtnProxy");
        int iLJ = item.LJ();
        int iLIZIZ = item.LIZIZ();
        final int iLIZ = C2184741AVp.LIZ(iLJ, iLIZIZ, i);
        GoldBoosterDialogDowngradeImpl.LIZ().mobClickSuccessEvent("item", String.valueOf(iLIZ), new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.GOLD_INTERACTION.getValue(), -1));
        String str5 = "";
        if (iLIZ != 1) {
            if (iLIZ != 2) {
                if (iLIZ != 3) {
                    if (iLIZ == 4) {
                        this.b.postValue(Boolean.TRUE);
                        followBtnProxy.LIZ();
                        return;
                    }
                    return;
                }
                this.b.postValue(Boolean.TRUE);
                followBtnProxy.LIZ();
                return;
            }
            this.b.postValue(Boolean.TRUE);
            if (item.LJFF() == null || (aweme = this.g) == null) {
                return;
            }
            if (i != 0) {
                if (i != 2) {
                    return;
                }
                final String strLIZJ = C2184741AVp.LIZJ(item.LIZIZ(), item.LIZJ());
                SendGoldRequest sendGoldRequest = SendGoldApi.LIZ;
                Aweme aweme2 = this.g;
                if (aweme2 == null || (liteInfoV24 = aweme2.getLiteInfoV2()) == null || (str3 = liteInfoV24.taskToken) == null) {
                    str3 = "";
                }
                Aweme aweme3 = this.g;
                if (aweme3 == null || (authorUid = aweme3.getAuthorUid()) == null) {
                    authorUid = "";
                }
                Aweme aweme4 = this.g;
                if (aweme4 != null && (liteInfoV23 = aweme4.getLiteInfoV2()) != null && (str4 = liteInfoV23.socialLibraInfo) != null) {
                    str5 = str4;
                }
                Disposable disposableSubscribe = SendGoldApi.LIZIZ(str3, authorUid, str5, this instanceof C2184731AVo).subscribe(new AConsumerS133S0100000_46((Function1) new Function1<C1139710feg<C2184901AWf>, Unit>() { // from class: com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionBaseViewModel$onGoldInteractionClick$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C1139710feg<C2184901AWf> c1139710feg) {
                        String uid;
                        C1139710feg<C2184901AWf> c1139710feg2 = c1139710feg;
                        FragmentActivity fragmentActivity2 = fragmentActivity;
                        String aid = null;
                        if (fragmentActivity2 != null) {
                            GoldInteractionBaseViewModel goldInteractionBaseViewModel = this;
                            final C2184761AVr c2184761AVr = item;
                            final Function1<Integer, Unit> function12 = function1;
                            C2184911AWg c2184911AWg = SendGoldFragment.Companion;
                            Aweme aweme5 = goldInteractionBaseViewModel.g;
                            C2184901AWf c2184901AWfLIZ = c1139710feg2.LIZ();
                            String str6 = goldInteractionBaseViewModel.h;
                            User userLJFF = c2184761AVr.LJFF();
                            if (userLJFF != null) {
                                uid = userLJFF.getUid();
                            } else {
                                uid = null;
                            }
                            InterfaceC2184951AWk interfaceC2184951AWk = new InterfaceC2184951AWk() { // from class: X.1AVt
                                @Override // X.InterfaceC2184951AWk
                                public final void LIZ() {
                                }

                                @Override // X.InterfaceC2184951AWk
                                public final void LIZIZ() {
                                    c2184761AVr.LJIIIIZZ(5);
                                    Function1<Integer, Unit> function13 = function12;
                                    if (function13 != null) {
                                        function13.invoke(5);
                                    }
                                }
                            };
                            c2184911AWg.getClass();
                            C2184911AWg.LIZ(aweme5, c2184901AWfLIZ, str6, uid, "send_back", null, interfaceC2184951AWk).show(fragmentActivity2.getSupportFragmentManager(), "SendGoldFragment");
                        }
                        ALog.i("GoldInteractionBaseViewModel", "click sendBack btn: getGiftPanel success");
                        Function1<Integer, Unit> function13 = function1;
                        if (function13 != null) {
                            function13.invoke(Integer.valueOf(iLIZ));
                        }
                        GoldInteractionBaseViewModel goldInteractionBaseViewModel2 = this;
                        Aweme aweme6 = goldInteractionBaseViewModel2.g;
                        C2184761AVr c2184761AVr2 = item;
                        boolean zAl1 = goldInteractionBaseViewModel2.al1();
                        GoldInteractionBaseViewModel goldInteractionBaseViewModel3 = this;
                        C1AWD.LJIIIIZZ(aweme6, c2184761AVr2, zAl1, goldInteractionBaseViewModel3.h, "return_gold_coins", goldInteractionBaseViewModel3.i, 1, "right_button", strLIZJ);
                        Aweme aweme7 = this.g;
                        if (aweme7 != null) {
                            aid = aweme7.getAid();
                        }
                        C1AWD.LIZJ(1, 0, aid, "balance_repay");
                        return Unit.INSTANCE;
                    }
                }, 134), new AConsumerS133S0100000_46((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionBaseViewModel$onGoldInteractionClick$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        int errorNumber;
                        String aid;
                        String authorUid2;
                        String uid;
                        Throwable th2 = th;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("click sendBack btn: getGiftPanel fail error=");
                        sb.append(th2.getMessage());
                        ALog.e("GoldInteractionBaseViewModel", StringBuilderCache.release(sb));
                        Function1<Integer, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(Integer.valueOf(iLIZ));
                        }
                        String aid2 = null;
                        if (!(th2 instanceof LuckyCatRequestException)) {
                            Aweme aweme5 = this.g;
                            if (aweme5 != null) {
                                aid = aweme5.getAid();
                            } else {
                                aid = null;
                            }
                            Aweme aweme6 = this.g;
                            if (aweme6 != null) {
                                authorUid2 = aweme6.getAuthorUid();
                            } else {
                                authorUid2 = null;
                            }
                            User userLJFF = item.LJFF();
                            if (userLJFF != null) {
                                uid = userLJFF.getUid();
                            } else {
                                uid = null;
                            }
                            String currentUserId = this.getCurrentUserId();
                            GoldInteractionBaseViewModel goldInteractionBaseViewModel = this;
                            goldInteractionBaseViewModel.getClass();
                            C1AWD.LIZIZ(aid, authorUid2, uid, currentUserId, "return_gold_coins", goldInteractionBaseViewModel instanceof C2184731AVo);
                            errorNumber = -1;
                        } else {
                            errorNumber = ((LuckyCatRequestException) th2).getErrorNumber();
                        }
                        GoldInteractionBaseViewModel goldInteractionBaseViewModel2 = this;
                        Aweme aweme7 = goldInteractionBaseViewModel2.g;
                        C2184761AVr c2184761AVr = item;
                        boolean zAl1 = goldInteractionBaseViewModel2.al1();
                        GoldInteractionBaseViewModel goldInteractionBaseViewModel3 = this;
                        C1AWD.LJIIIIZZ(aweme7, c2184761AVr, zAl1, goldInteractionBaseViewModel3.h, "return_gold_coins", goldInteractionBaseViewModel3.i, 0, "right_button", strLIZJ);
                        Aweme aweme8 = this.g;
                        if (aweme8 != null) {
                            aid2 = aweme8.getAid();
                        }
                        C1AWD.LIZJ(0, errorNumber, aid2, "balance_repay");
                        return Unit.INSTANCE;
                    }
                }, 134));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                hl1(disposableSubscribe);
                return;
            }
            SendGoldRequest sendGoldRequest2 = SendGoldApi.LIZ;
            Intrinsics.checkNotNull(aweme);
            String aid = aweme.getAid();
            Intrinsics.checkNotNull(aid);
            Aweme aweme5 = this.g;
            Intrinsics.checkNotNull(aweme5);
            String authorUid2 = aweme5.getAuthorUid();
            Intrinsics.checkNotNullExpressionValue(authorUid2, "getAuthorUid(...)");
            String currentUserId = getCurrentUserId();
            User userLJFF = item.LJFF();
            Intrinsics.checkNotNull(userLJFF);
            String uid = userLJFF.getUid();
            Intrinsics.checkNotNull(uid);
            String str6 = this.h;
            Aweme aweme6 = this.g;
            if (aweme6 != null && (liteInfoV22 = aweme6.getLiteInfoV2()) != null && (str2 = liteInfoV22.taskToken) != null) {
                str5 = str2;
            }
            Disposable disposableSubscribe2 = SendGoldApi.LJII(aid, authorUid2, currentUserId, uid, str6, str5, "", 0, 0, 0, false).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS52S0301000_46(this, (GoldInteractionBaseViewModel) item, (C2184761AVr) iLIZIZ, (int) function1, (Function1<? super Integer, Unit>) 3), 134), new AConsumerS133S0100000_46((Function1) new ALambdaS52S0301000_46(this, (GoldInteractionBaseViewModel) item, (C2184761AVr) function1, (Function1<? super Integer, Unit>) iLIZ, 4), 134));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            hl1(disposableSubscribe2);
            return;
        }
        this.b.postValue(Boolean.TRUE);
        if (this.g == null || item.LJFF() == null) {
            return;
        }
        SendGoldRequest sendGoldRequest3 = SendGoldApi.LIZ;
        Aweme aweme7 = this.g;
        Intrinsics.checkNotNull(aweme7);
        String aid2 = aweme7.getAid();
        Intrinsics.checkNotNull(aid2);
        Aweme aweme8 = this.g;
        Intrinsics.checkNotNull(aweme8);
        String authorUid3 = aweme8.getAuthorUid();
        Intrinsics.checkNotNullExpressionValue(authorUid3, "getAuthorUid(...)");
        User userLJFF2 = item.LJFF();
        Intrinsics.checkNotNull(userLJFF2);
        String uid2 = userLJFF2.getUid();
        Intrinsics.checkNotNull(uid2);
        String currentUserId2 = getCurrentUserId();
        Aweme aweme9 = this.g;
        if (aweme9 != null && (liteInfoV2 = aweme9.getLiteInfoV2()) != null && (str = liteInfoV2.taskToken) != null) {
            str5 = str;
        }
        Disposable disposableSubscribe3 = SendGoldApi.LJI(aid2, authorUid3, uid2, currentUserId2, str5, this instanceof C2184731AVo).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS52S0301000_46(this, (GoldInteractionBaseViewModel) item, (C2184761AVr) i, (int) function1, (Function1<? super Integer, Unit>) 2), 134), new AConsumerS133S0100000_46((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionBaseViewModel$onGoldInteractionClick$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                String aid3;
                String aid4;
                String authorUid4;
                Throwable th2 = th;
                GoldInteractionBaseViewModel goldInteractionBaseViewModel = this.this$0;
                Aweme aweme10 = goldInteractionBaseViewModel.g;
                C2184761AVr c2184761AVr = item;
                User userLJFF3 = c2184761AVr.LJFF();
                Intrinsics.checkNotNull(userLJFF3);
                String uid3 = userLJFF3.getUid();
                String str7 = "";
                if (uid3 == null) {
                    uid3 = "";
                }
                goldInteractionBaseViewModel.el1(aweme10, c2184761AVr, uid3, false, i);
                this.this$0.b.postValue(Boolean.FALSE);
                Function1<Integer, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(iLIZ));
                }
                if (!(th2 instanceof LuckyCatRequestException)) {
                    Aweme aweme11 = this.this$0.g;
                    String uid4 = null;
                    if (aweme11 != null) {
                        aid4 = aweme11.getAid();
                    } else {
                        aid4 = null;
                    }
                    Aweme aweme12 = this.this$0.g;
                    if (aweme12 != null) {
                        authorUid4 = aweme12.getAuthorUid();
                    } else {
                        authorUid4 = null;
                    }
                    User userLJFF4 = item.LJFF();
                    if (userLJFF4 != null) {
                        uid4 = userLJFF4.getUid();
                    }
                    String currentUserId3 = this.this$0.getCurrentUserId();
                    GoldInteractionBaseViewModel goldInteractionBaseViewModel2 = this.this$0;
                    goldInteractionBaseViewModel2.getClass();
                    C1AWD.LIZIZ(aid4, authorUid4, uid4, currentUserId3, "receive_gold_coins", goldInteractionBaseViewModel2 instanceof C2184731AVo);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive gold fail, aid=");
                Aweme aweme13 = this.this$0.g;
                if (aweme13 != null && (aid3 = aweme13.getAid()) != null) {
                    str7 = aid3;
                }
                sb.append(str7);
                sb.append(", error=");
                sb.append(th2.getMessage());
                ALog.e("GoldInteractionBaseViewModel", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 134));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        hl1(disposableSubscribe3);
    }

    public final void gl1(int i, FragmentActivity fragmentActivity, C2184761AVr c2184761AVr, C2184711AVm followBtnProxy, Function1 function1) {
        String aid;
        String authorUid;
        String uid;
        String str;
        String str2;
        AwemeLiteStruct liteInfoV2;
        AwemeLiteStruct liteInfoV22;
        User userLJFF;
        IExternalConversationService conversationService;
        C2184761AVr item = c2184761AVr;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(followBtnProxy, "followBtnProxy");
        int iLIZLLL = C2184741AVp.LIZLLL(item.LIZIZ(), item.LIZJ(), i, item.LJ());
        if (iLIZLLL != 1) {
            if (iLIZLLL != 2) {
                String str3 = "null";
                String str4 = "left_button";
                if (iLIZLLL != 3) {
                    if (iLIZLLL == 4) {
                        if (i != 2) {
                            str4 = "right_button";
                        }
                        String strLIZIZ = "private_chat";
                        if (i == 2) {
                            str3 = "private_chat";
                        }
                        int iLIZ = C2184741AVp.LIZ(item.LJ(), item.LIZIZ(), i);
                        if (i == 2) {
                            strLIZIZ = C2184741AVp.LIZIZ(iLIZ, i, 0, true);
                        }
                        C1AWD.LJIIIIZZ(this.g, item, al1(), this.h, strLIZIZ, this.i, 1, str4, str3);
                        if (fragmentActivity != null && (userLJFF = item.LJFF()) != null) {
                            IIMService iIMService = IMProxy.get();
                            if (iIMService != null && (conversationService = iIMService.getConversationService()) != null) {
                                C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
                                c0lkr.LIZIZ = userLJFF.getUid();
                                c0lkr.LJI = "comment_board_private_chat";
                                conversationService.LJIILL(fragmentActivity, c0lkr.LIZ(), null);
                            }
                            function1.invoke(Integer.valueOf(iLIZLLL));
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (fragmentActivity == null) {
                    return;
                }
                try {
                    User userLJFF2 = item.LJFF();
                    if (userLJFF2 != null) {
                        C1079740e5x.LIZ(fragmentActivity, userLJFF2, this.g, "送的金币", "comment_board_thanks_friends");
                    }
                    if (this.g != null) {
                        if (i != 2) {
                            str4 = "right_button";
                        }
                        String strLIZIZ2 = "thanks_friends";
                        if (i == 2) {
                            str3 = "thanks_friends";
                        }
                        int iLIZ2 = C2184741AVp.LIZ(item.LJ(), item.LIZIZ(), i);
                        if (i == 2) {
                            strLIZIZ2 = C2184741AVp.LIZIZ(iLIZ2, i, 0, true);
                        }
                        SendGoldRequest sendGoldRequest = SendGoldApi.LIZ;
                        Aweme aweme = this.g;
                        if (aweme == null || (aid = aweme.getAid()) == null) {
                            aid = "0";
                        }
                        Aweme aweme2 = this.g;
                        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
                            authorUid = "0";
                        }
                        String currentUserId = getCurrentUserId();
                        User userLJFF3 = item.LJFF();
                        if (userLJFF3 == null || (uid = userLJFF3.getUid()) == null) {
                            uid = "0";
                        }
                        boolean z = this instanceof C2184731AVo;
                        Aweme aweme3 = this.g;
                        if (aweme3 == null || (liteInfoV22 = aweme3.getLiteInfoV2()) == null || (str = liteInfoV22.taskToken) == null) {
                            str = "";
                        }
                        Aweme aweme4 = this.g;
                        if (aweme4 == null || (liteInfoV2 = aweme4.getLiteInfoV2()) == null || (str2 = liteInfoV2.socialLibraInfo) == null) {
                            str2 = "";
                        }
                        Single singleLJIIIZ = SendGoldApi.LJIIIZ(aid, authorUid, currentUserId, uid, str, str2, z);
                        AConsumerS133S0100000_46 aConsumerS133S0100000_46 = new AConsumerS133S0100000_46((Function1) new ALambdaS8S3200000_46(this, item, strLIZIZ2, str4, str3, 1), 134);
                        item = item;
                        Disposable disposableSubscribe = singleLJIIIZ.subscribe(aConsumerS133S0100000_46, new AConsumerS133S0100000_46((Function1) new ALambdaS8S3200000_46(this, item, strLIZIZ2, str4, str3, 2), 134));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        hl1(disposableSubscribe);
                    }
                    item.LJII();
                    function1.invoke(Integer.valueOf(C2184741AVp.LIZLLL(item.LIZIZ(), item.LIZJ(), i, item.LJ())));
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.inc1.sen7.vm.gol21", "omsbtcl", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onMsgBtnClick MSG_BTN_APPRECIATE error: ");
                    sb.append(e.getMessage());
                    ALog.e("GoldInteractionBaseViewModel", StringBuilderCache.release(sb));
                    return;
                }
            }
            followBtnProxy.LIZ();
            return;
        }
        followBtnProxy.LIZ();
    }
}
