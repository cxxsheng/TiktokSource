package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import X.C0FF8;
import X.C1706850uPQ;
import X.C1722330uoO;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public class ReadCellUIV2 extends StubCellUI<ReadStateV2> {
    public ImageView avatarImageView;
    public DmtTextView readStateTextEndView;
    public DmtTextView readStateTextPreView;
    public final int MAX_AVATAR_SHOW = 3;
    public final double AVATAR_RADIUS_SIZE = 7.5d;
    public final Lazy mainScope$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(206));
    public boolean cacheUserValid = true;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.ppr;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d1afe;
    }

    public final int getMAX_AVATAR_SHOW() {
        return this.MAX_AVATAR_SHOW;
    }

    private final CoroutineScope getMainScope() {
        return (CoroutineScope) this.mainScope$delegate.getValue();
    }

    private final void setClickListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMMyView(), new ACListenerS40S0100000_2(this, 2404));
    }

    private final SessionInfo getSessionInfo() {
        String strCellName;
        AbsCellLogic absCellLogic;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (absCellLogic = (AbsCellLogic) cellInteractLIZ.LJIJI(ReadStateCellV2Logic.class)) != null) {
            strCellName = absCellLogic.cellName();
        } else {
            strCellName = null;
        }
        CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
        if (cellInteractLIZ2 == null) {
            return null;
        }
        return cellInteractLIZ2.LJ(strCellName);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        View mMyView = getMMyView();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mMyView, R.id._23d_res_0x7f0abcad);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.readStateTextPreView = dmtTextView;
        DmtTextView dmtTextView2 = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("readStateTextPreView");
            dmtTextView = null;
        }
        dmtTextView.setVisibility(0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mMyView, R.id._23c_res_0x7f0abcac);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DmtTextView dmtTextView3 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.readStateTextEndView = dmtTextView3;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("readStateTextEndView");
        } else {
            dmtTextView2 = dmtTextView3;
        }
        dmtTextView2.setVisibility(0);
        this.avatarImageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mMyView, R.id.ney);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mMyView, R.id._23b_res_0x7f0abcab);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            IMExtKt.setBottomMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, ZoomUtils.LJI(context, 6));
            Context context2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            IMExtKt.LJIILL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, ZoomUtils.LJI(context2, 6));
        }
        setClickListener();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadCellUIV2$loadBitmap$2", f = "ReadStateCellV2Logic.kt", i = {0}, l = {202}, m = "invokeSuspend", n = {"realUsers"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadCellUIV2$loadBitmap$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ReadStateV2 $state;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ReadStateV2 readStateV2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$state = readStateV2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = ReadCellUIV2.this.new AnonymousClass2(this.$state, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadCellUIV2$loadBitmap$2$1", f = "ReadStateCellV2Logic.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadCellUIV2$loadBitmap$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ ArrayList<IMUser> $realUsers;
            public final /* synthetic */ ReadStateV2 $state;
            public int label;
            public final /* synthetic */ ReadCellUIV2 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ReadStateV2 readStateV2, ReadCellUIV2 readCellUIV2, ArrayList<IMUser> arrayList, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$state = readStateV2;
                this.this$0 = readCellUIV2;
                this.$realUsers = arrayList;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$state, this.this$0, this.$realUsers, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                List listTake;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    List<Long> userAvatars = this.$state.getUserAvatars();
                    if (userAvatars != null && (listTake = CollectionsKt___CollectionsKt.take(userAvatars, this.this$0.getMAX_AVATAR_SHOW())) != null) {
                        ArrayList<IMUser> arrayList = this.$realUsers;
                        Iterator it = listTake.iterator();
                        while (it.hasNext()) {
                            long jLongValue = ((Number) it.next()).longValue();
                            C0FF8 c0ff8 = new C0FF8();
                            c0ff8.LIZ.LIZ = String.valueOf(jLongValue);
                            UserRequestParam userRequestParam = c0ff8.LIZ;
                            userRequestParam.LJ = "ReadStateController-getIMUser-uid-secuid";
                            IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                            if (iMUserLJJ != null) {
                                arrayList.add(iMUserLJJ);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList arrayList;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    arrayList = (ArrayList) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                arrayList = new ArrayList();
                Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, ImThreadManager.LJ(), null, new AnonymousClass1(this.$state, ReadCellUIV2.this, arrayList, null), 2, null);
                this.L$0 = arrayList;
                this.label = 1;
                if (jobLaunch$default.join(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            int size = arrayList.size();
            final Bitmap[] bitmapArr = new Bitmap[size];
            final int iLJ = ZoomUtils.LJ(ReadCellUIV2.this.getMHolderContext().getContext(), ReadCellUIV2.this.AVATAR_RADIUS_SIZE) * 2;
            final AtomicInteger atomicInteger = new AtomicInteger(size);
            for (final int i2 = 0; i2 < size; i2++) {
                Object obj2 = arrayList.get(i2);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
                UrlModel avatarThumb = ((IMUser) obj2).getAvatarThumb();
                final ReadCellUIV2 readCellUIV2 = ReadCellUIV2.this;
                ConsumerC consumerC = new ConsumerC() { // from class: X.0LkT
                    @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
                    public final void accept(Object obj3) {
                        int width;
                        Bitmap bitmap = (Bitmap) obj3;
                        if (bitmap != null) {
                            bitmapArr[i2] = bitmap;
                        }
                        if (atomicInteger.decrementAndGet() == 0) {
                            ImageView imageView = readCellUIV2.avatarImageView;
                            if (imageView != null) {
                                C1707880uR5.LJFF(imageView);
                            }
                            Bitmap[] bitmapArr2 = bitmapArr;
                            if (bitmap != null) {
                                width = bitmap.getWidth();
                            } else {
                                width = 0;
                            }
                            Bitmap bitmapLIZ = C555960LkV.LIZ(bitmapArr2, Math.max(width, iLJ));
                            ImageView imageView2 = readCellUIV2.avatarImageView;
                            if (imageView2 != null) {
                                imageView2.setImageBitmap(bitmapLIZ);
                            }
                        }
                    }
                };
                imFrescoUtils.getClass();
                ImFrescoUtils.LJ(iLJ, iLJ, consumerC, avatarThumb, "ReadStateController0");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    private final void loadBitmap(ReadStateV2 readStateV2) throws NumberFormatException {
        int size;
        ?? EmptyList;
        long j;
        if (this.cacheUserValid) {
            List<IMUser> cacheUserList = readStateV2.getCacheUserList();
            if (cacheUserList != null) {
                size = cacheUserList.size();
                if (size > 0) {
                    final int iLJ = ZoomUtils.LJ(getMHolderContext().getContext(), this.AVATAR_RADIUS_SIZE) * 2;
                    final Bitmap[] bitmapArr = new Bitmap[size];
                    final AtomicInteger atomicInteger = new AtomicInteger(size);
                    final int i = 0;
                    do {
                        IMUser iMUser = cacheUserList.get(i);
                        ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
                        UrlModel avatarThumb = iMUser.getAvatarThumb();
                        ConsumerC consumerC = new ConsumerC() { // from class: X.0LkU
                            @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
                            public final void accept(Object obj) {
                                int width;
                                Bitmap bitmap = (Bitmap) obj;
                                if (bitmap != null) {
                                    bitmapArr[i] = bitmap;
                                }
                                if (atomicInteger.decrementAndGet() == 0) {
                                    ImageView imageView = this.avatarImageView;
                                    if (imageView != null) {
                                        C1707880uR5.LJFF(imageView);
                                    }
                                    Bitmap[] bitmapArr2 = bitmapArr;
                                    if (bitmap != null) {
                                        width = bitmap.getWidth();
                                    } else {
                                        width = 0;
                                    }
                                    Bitmap bitmapLIZ = C555960LkV.LIZ(bitmapArr2, Math.max(width, iLJ));
                                    ImageView imageView2 = this.avatarImageView;
                                    if (imageView2 != null) {
                                        imageView2.setImageBitmap(bitmapLIZ);
                                    }
                                }
                            }
                        };
                        imFrescoUtils.getClass();
                        ImFrescoUtils.LJ(iLJ, iLJ, consumerC, avatarThumb, "ReadStateController_cache");
                        i++;
                    } while (i < size);
                }
            } else {
                size = 0;
            }
            List<IMUser> cacheUserList2 = readStateV2.getCacheUserList();
            if (cacheUserList2 != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(cacheUserList2, 10));
                Iterator it = cacheUserList2.iterator();
                while (it.hasNext()) {
                    String uid = ((IMUser) it.next()).getUid();
                    if (uid != null) {
                        j = Long.parseLong(uid);
                    } else {
                        j = -1;
                    }
                    EmptyList.add(Long.valueOf(j));
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            this.cacheUserValid = !C1706850uPQ.LJI(readStateV2.getUserAvatars(), EmptyList);
            IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cache size ");
            sb.append(size);
            sb.append(' ');
            sb.append(this.cacheUserValid);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (this.cacheUserValid) {
                return;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(getMainScope(), null, null, new AnonymousClass2(readStateV2, null), 3, null);
    }

    private final void applyGravityForView(View view, int i) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.gravity = i;
        if (view != null) {
            view.requestLayout();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws NumberFormatException {
        onBindState((ReadStateV2) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ReadStateV2 state, int i, List<? extends Object> payloads) throws NumberFormatException {
        String conversationId;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getShow() && !Intrinsics.areEqual(state.getEndText(), "")) {
            inflate();
            getMMyView().setVisibility(0);
            DmtTextView dmtTextView = this.readStateTextEndView;
            DmtTextView dmtTextView2 = null;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("readStateTextEndView");
                dmtTextView = null;
            }
            dmtTextView.setText(state.getEndText());
            SessionInfo sessionInfo = getSessionInfo();
            if (sessionInfo != null) {
                conversationId = sessionInfo.getConversationId();
            } else {
                conversationId = null;
            }
            SessionInfo sessionInfo2 = getSessionInfo();
            if (sessionInfo2 != null) {
                boolValueOf = Boolean.valueOf(sessionInfo2.getFromHalfScreen());
            } else {
                boolValueOf = null;
            }
            if (C1722330uoO.LIZ(boolValueOf, conversationId)) {
                DmtTextView dmtTextView3 = this.readStateTextPreView;
                if (dmtTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("readStateTextPreView");
                    dmtTextView3 = null;
                }
                C1722330uoO.LJII(dmtTextView3, Boolean.valueOf(C1722330uoO.LIZ), null);
                DmtTextView dmtTextView4 = this.readStateTextEndView;
                if (dmtTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("readStateTextEndView");
                    dmtTextView4 = null;
                }
                C1722330uoO.LJII(dmtTextView4, Boolean.valueOf(C1722330uoO.LIZ), null);
            }
            View mMyView = getMMyView();
            StringBuilder sb = StringBuilderCache.get();
            DmtTextView dmtTextView5 = this.readStateTextPreView;
            if (dmtTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("readStateTextPreView");
                dmtTextView5 = null;
            }
            sb.append((Object) dmtTextView5.getText());
            DmtTextView dmtTextView6 = this.readStateTextEndView;
            if (dmtTextView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("readStateTextEndView");
            } else {
                dmtTextView2 = dmtTextView6;
            }
            sb.append((Object) dmtTextView2.getText());
            mMyView.setContentDescription(StringBuilderCache.release(sb));
        } else {
            getMMyView().setVisibility(8);
        }
        if (getHasInflated()) {
            if (state.getShow() && state.getUserAvatars() != null) {
                loadBitmap(state);
                ImageView imageView = this.avatarImageView;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    return;
                }
                return;
            }
            ImageView imageView2 = this.avatarImageView;
            if (imageView2 == null) {
                return;
            }
            imageView2.setVisibility(8);
        }
    }
}
