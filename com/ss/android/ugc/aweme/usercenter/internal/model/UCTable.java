package com.ss.android.ugc.aweme.usercenter.internal.model;

import X.C376460Eif;
import X.C378670EmE;
import X.C378730EmK;
import X.C379440EnT;
import X.InterfaceC379550Ene;
import X.InterfaceC379740Enx;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.experiment.UcTableBlockEnableSettings;
import com.ss.android.ugc.aweme.usercenter.experiment.UcTableCloseFriendEnableSettings;
import com.ss.android.ugc.aweme.usercenter.experiment.UcTableColorRingEnableExperiments;
import com.ss.android.ugc.aweme.usercenter.experiment.UcTableFamiliarEnableExperiments;
import com.ss.android.ugc.aweme.usercenter.experiment.UcTableFriendEnableExperiments;
import com.ss.android.ugc.aweme.usercenter.experiment.UcTableNotOtherShowEnableSettings;
import com.ss.android.ugc.aweme.usercenter.experiment.UcTableNotShowEnableSettings;
import com.ss.android.ugc.aweme.usercenter.experiment.UcTableReverseBlockEnableSettings;
import com.ss.android.ugc.aweme.usercenter.experiment.UcTableReverseNotOtherShowEnableSettings;
import com.ss.android.ugc.aweme.usercenter.experiment.UcTableUserEnableExperiments;
import com.ss.android.ugc.aweme.usercenter.internal.db.UserCenterDbStorage;
import com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage;
import com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorageIns;
import com.ss.android.ugc.aweme.usercenter.internal.table.confidence.UcTableFamiliarConfidenceEnableSettings;
import com.ss.android.ugc.aweme.usercenter.internal.table.mate.UcTableMateEnableSettings;
import com.ss.android.ugc.aweme.usercenter.internal.table.userv2.UcTableBasicUserV2EnableSettings;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserModel;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserV2IdlModel;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserV2Model;
import com.ss.android.ugc.aweme.usercenter.model.BlockModel;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendModel;
import com.ss.android.ugc.aweme.usercenter.model.ColorRingModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarConfidenceIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarConfidenceModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarModel;
import com.ss.android.ugc.aweme.usercenter.model.FriendModel;
import com.ss.android.ugc.aweme.usercenter.model.MateIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.MateModel;
import com.ss.android.ugc.aweme.usercenter.model.NotOtherShowModel;
import com.ss.android.ugc.aweme.usercenter.model.NotShowModel;
import com.ss.android.ugc.aweme.usercenter.model.PrivacyIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.ReverseBlockModel;
import com.ss.android.ugc.aweme.usercenter.model.ReverseNotOtherShowModel;
import com.ss.android.ugc.aweme.usercenter.model.table.follow.FollowIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.table.follow.FollowRelationModel;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class UCTable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UCTable[] $VALUES;
    public static final UCTable BASIC_USER;
    public static final UCTable BASIC_USER_V2;
    public static final UCTable BLOCK;
    public static final UCTable CLOSE_FRIEND;
    public static final UCTable COLOR_RING;
    public static final C376460Eif Companion;
    public static final UCTable FAMILIAR;
    public static final UCTable FAMILIAR_CONFIDENCE;
    public static final UCTable FOLLOW;
    public static final UCTable FRIEND;
    public static final UCTable MATE;
    public static final UCTable NOT_OTHER_SHOW;
    public static final UCTable NOT_SHOW;
    public static final UCTable REVERSE_BLOCK;
    public static final UCTable REVERSE_NOT_OTHER_SHOW;
    public final ApiTable apiTable;
    public final C379440EnT config;
    public final InterfaceC379740Enx delegate;
    public final String idlTableName;

    public static EnumEntries<UCTable> getEntries() {
        return $ENTRIES;
    }

    public final ApiTable getApiTable() {
        return this.apiTable;
    }

    public final C379440EnT getConfig() {
        return this.config;
    }

    public final InterfaceC379740Enx getDelegate() {
        return this.delegate;
    }

    public final String getIdlTableName() {
        return this.idlTableName;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.idlTableName;
    }

    public final InterfaceC379550Ene<?, ?> getStorage() {
        return TableStorageIns.LIZ.LJII(this);
    }

    public final boolean isMigrateNewArch() {
        return C378730EmK.LIZJ(this.idlTableName);
    }

    public final boolean isNotDowngrade() {
        return this.delegate.LIZ();
    }

    public static UCTable[] values() {
        return (UCTable[]) $VALUES.clone();
    }

    public final boolean isMultiSync() {
        if (this.config.LIZJ == SyncRequestType.Multiple) {
            return true;
        }
        return false;
    }

    public final boolean isSyncEnable() {
        if (isTableAndUCEnable() && !isMigrateNewArch()) {
            return true;
        }
        return false;
    }

    public final boolean isTableAndUCEnable() {
        if (UserCenterUtils.LIZ() && isNotDowngrade()) {
            return true;
        }
        return false;
    }

    public final boolean hasSync() {
        Intrinsics.checkNotNullParameter(this, "table");
        Keva kevaLIZ = C378670EmE.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sync_");
        sb.append(getIdlTableName());
        return kevaLIZ.getBoolean(StringBuilderCache.release(sb), false);
    }

    static {
        C379440EnT c379440EnT = new C379440EnT();
        c379440EnT.LIZ = true;
        c379440EnT.LIZIZ = true;
        SyncRequestType syncRequestType = SyncRequestType.Single;
        c379440EnT.LIZ(syncRequestType);
        UCTable uCTable = new UCTable("FRIEND", 0, "friend", c379440EnT, ApiTable.Friend, new InterfaceC379740Enx() { // from class: X.0Eoq
            @Override // X.InterfaceC379740Enx
            public final InterfaceC379210En6<InterfaceC379220En7, BaseIdlModel, AbstractC380560EpH> LIZJ() {
                C380450Ep6 c380450Ep6 = C380450Ep6.LIZ;
                Intrinsics.checkNotNull(c380450Ep6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.usercenter.internal.model.row.IModelConverter<com.ss.android.ugc.aweme.usercenter.model.IUCModel, com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel, com.ss.android.ugc.aweme.usercenter.internal.db.entity.BaseEntity>");
                return c380450Ep6;
            }

            @Override // X.InterfaceC379740Enx
            public final boolean LIZ() {
                return ((Boolean) UcTableFriendEnableExperiments.LIZ.getValue()).booleanValue();
            }

            @Override // X.InterfaceC379740Enx
            public final InterfaceC379550Ene<?, ?> LIZIZ(String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                return new TableStorage<FriendModel, C380470Ep8>(uid) { // from class: X.0Eoh
                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final C380600EpL<AbstractC380720EpX> LJIIJ() {
                        C380210Eoi c380210EoiLIZIZ;
                        Lazy lazy = UserCenterDbStorage.LIZ;
                        String str = this.LIZ;
                        if (UCTable.FRIEND.isTableAndUCEnable() && (c380210EoiLIZIZ = UserCenterDbStorage.LIZIZ(str)) != null) {
                            return new C380600EpL<>(c380210EoiLIZIZ.LIZ.LJIIJ(), c380210EoiLIZIZ);
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(UCTable.FRIEND, uid);
                        Intrinsics.checkNotNullParameter(uid, "uid");
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final InterfaceC379220En7 LJIIJJI(AbstractC380560EpH abstractC380560EpH) {
                        C380470Ep8 e = (C380470Ep8) abstractC380560EpH;
                        Intrinsics.checkNotNullParameter(e, "e");
                        return C380450Ep6.LJIIIIZZ(C380450Ep6.LJII(e));
                    }
                };
            }
        });
        FRIEND = uCTable;
        C379440EnT c379440EnT2 = new C379440EnT();
        c379440EnT2.LIZ = true;
        c379440EnT2.LIZIZ = false;
        Intrinsics.checkNotNullParameter(syncRequestType, "<set-?>");
        c379440EnT2.LIZJ = syncRequestType;
        UCTable uCTable2 = new UCTable("FAMILIAR", 1, "familiar", c379440EnT2, ApiTable.Familiar, new InterfaceC379740Enx() { // from class: X.0Eop
            @Override // X.InterfaceC379740Enx
            public final InterfaceC379210En6<InterfaceC379220En7, BaseIdlModel, AbstractC380560EpH> LIZJ() {
                C381520Eqp c381520Eqp = C381520Eqp.LIZ;
                Intrinsics.checkNotNull(c381520Eqp, "null cannot be cast to non-null type com.ss.android.ugc.aweme.usercenter.internal.model.row.IModelConverter<com.ss.android.ugc.aweme.usercenter.model.IUCModel, com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel, com.ss.android.ugc.aweme.usercenter.internal.db.entity.BaseEntity>");
                return c381520Eqp;
            }

            @Override // X.InterfaceC379740Enx
            public final boolean LIZ() {
                Lazy lazy = UcTableFamiliarEnableExperiments.LIZ;
                return ((Boolean) UcTableFamiliarEnableExperiments.LIZ.getValue()).booleanValue();
            }

            @Override // X.InterfaceC379740Enx
            public final InterfaceC379550Ene<?, ?> LIZIZ(String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                return new TableStorage<FamiliarModel, C381450Eqi>(uid) { // from class: X.0Eof
                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final C380600EpL<AbstractC380770Epc> LJIIJ() {
                        Lazy lazy = UserCenterDbStorage.LIZ;
                        String str = this.LIZ;
                        if (!UCTable.FAMILIAR.isTableAndUCEnable()) {
                            C381440Eqh.LIZIZ("familiar master table has been degraded.", null);
                        } else {
                            C380210Eoi c380210EoiLIZIZ = UserCenterDbStorage.LIZIZ(str);
                            if (c380210EoiLIZIZ != null) {
                                return new C380600EpL<>(c380210EoiLIZIZ.LIZ.LJIIIIZZ(), c380210EoiLIZIZ);
                            }
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(UCTable.FAMILIAR, uid);
                        Intrinsics.checkNotNullParameter(uid, "uid");
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final InterfaceC379220En7 LJIIJJI(AbstractC380560EpH abstractC380560EpH) {
                        C381450Eqi e = (C381450Eqi) abstractC380560EpH;
                        Intrinsics.checkNotNullParameter(e, "e");
                        return C381520Eqp.LJIIIZ(C381520Eqp.LJIIIIZZ(e));
                    }
                };
            }
        });
        FAMILIAR = uCTable2;
        C379440EnT c379440EnT3 = new C379440EnT();
        c379440EnT3.LIZ = false;
        c379440EnT3.LIZIZ = false;
        c379440EnT3.LIZJ = syncRequestType;
        c379440EnT3.LJ = 15000;
        UCTable uCTable3 = new UCTable("BASIC_USER", 2, "user", c379440EnT3, ApiTable.BasicUser, new InterfaceC379740Enx() { // from class: X.0Eoo
            @Override // X.InterfaceC379740Enx
            public final InterfaceC379210En6<InterfaceC379220En7, BaseIdlModel, AbstractC380560EpH> LIZJ() {
                C381540Eqr c381540Eqr = C381540Eqr.LIZ;
                Intrinsics.checkNotNull(c381540Eqr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.usercenter.internal.model.row.IModelConverter<com.ss.android.ugc.aweme.usercenter.model.IUCModel, com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel, com.ss.android.ugc.aweme.usercenter.internal.db.entity.BaseEntity>");
                return c381540Eqr;
            }

            @Override // X.InterfaceC379740Enx
            public final boolean LIZ() {
                return ((Boolean) UcTableUserEnableExperiments.LIZ.getValue()).booleanValue();
            }

            @Override // X.InterfaceC379740Enx
            public final InterfaceC379550Ene<?, ?> LIZIZ(String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                return new TableStorage<BasicUserModel, C381400Eqd>(uid) { // from class: X.0Eog
                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final C380600EpL<AbstractC380800Epf> LJIIJ() {
                        C380210Eoi c380210EoiLIZIZ;
                        Lazy lazy = UserCenterDbStorage.LIZ;
                        String str = this.LIZ;
                        if (UCTable.BASIC_USER.isTableAndUCEnable() && (c380210EoiLIZIZ = UserCenterDbStorage.LIZIZ(str)) != null) {
                            return new C380600EpL<>(c380210EoiLIZIZ.LIZ.LIZJ(), c380210EoiLIZIZ);
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(UCTable.BASIC_USER, uid);
                        Intrinsics.checkNotNullParameter(uid, "uid");
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final InterfaceC379220En7 LJIIJJI(AbstractC380560EpH abstractC380560EpH) {
                        C381400Eqd e = (C381400Eqd) abstractC380560EpH;
                        Intrinsics.checkNotNullParameter(e, "e");
                        return C381540Eqr.LJIIIIZZ(C381540Eqr.LJII(e));
                    }
                };
            }
        });
        BASIC_USER = uCTable3;
        C379440EnT c379440EnT4 = new C379440EnT();
        c379440EnT4.LIZ = true;
        c379440EnT4.LIZIZ = true;
        SyncRequestType syncRequestType2 = SyncRequestType.Multiple;
        c379440EnT4.LIZ(syncRequestType2);
        UCTable uCTable4 = new UCTable("MATE", 3, "mate", c379440EnT4, ApiTable.Mate, new InterfaceC379740Enx() { // from class: X.0EoI
            @Override // X.InterfaceC379740Enx
            public final InterfaceC379210En6<InterfaceC379220En7, BaseIdlModel, AbstractC380560EpH> LIZJ() {
                C379860Eo9 c379860Eo9 = C379860Eo9.LIZ;
                Intrinsics.checkNotNull(c379860Eo9, "null cannot be cast to non-null type com.ss.android.ugc.aweme.usercenter.internal.model.row.IModelConverter<com.ss.android.ugc.aweme.usercenter.model.IUCModel, com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel, com.ss.android.ugc.aweme.usercenter.internal.db.entity.BaseEntity>");
                return c379860Eo9;
            }

            @Override // X.InterfaceC379740Enx
            public final boolean LIZ() {
                if (((Boolean) UcTableMateEnableSettings.LIZ.getValue()).booleanValue() && ABManager.getInstance().getBooleanValue(true, "mate_uc_table_enable", 31744, true)) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC379740Enx
            public final InterfaceC379550Ene<?, ?> LIZIZ(final String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                return new TableStorage<MateModel, C380410Ep2>(uid) { // from class: X.0EoJ
                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final C380600EpL<AbstractC380790Epe> LJIIJ() {
                        C380210Eoi c380210EoiLIZIZ;
                        Lazy lazy = UserCenterDbStorage.LIZ;
                        String str = this.LIZ;
                        if (UCTable.MATE.isTableAndUCEnable() && (c380210EoiLIZIZ = UserCenterDbStorage.LIZIZ(str)) != null) {
                            return new C380600EpL<>(c380210EoiLIZIZ.LIZ.LJIIJJI(), c380210EoiLIZIZ);
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(UCTable.MATE, uid);
                        Intrinsics.checkNotNullParameter(uid, "uid");
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final InterfaceC379220En7 LJIIJJI(AbstractC380560EpH abstractC380560EpH) {
                        C380410Ep2 e = (C380410Ep2) abstractC380560EpH;
                        Intrinsics.checkNotNullParameter(e, "e");
                        MateIdlModel from = C379860Eo9.LJII(e);
                        Intrinsics.checkNotNullParameter(from, "from");
                        MateModel mateModel = new MateModel();
                        mateModel.copyFrom(from);
                        return mateModel;
                    }
                };
            }
        });
        MATE = uCTable4;
        C379440EnT c379440EnT5 = new C379440EnT();
        c379440EnT5.LIZ = false;
        c379440EnT5.LIZIZ = false;
        Intrinsics.checkNotNullParameter(syncRequestType2, "<set-?>");
        c379440EnT5.LIZJ = syncRequestType2;
        UCTable uCTable5 = new UCTable("BASIC_USER_V2", 4, "user_v2", c379440EnT5, ApiTable.BasicUserV2, new InterfaceC379740Enx() { // from class: X.0EoO
            @Override // X.InterfaceC379740Enx
            public final InterfaceC379210En6<InterfaceC379220En7, BaseIdlModel, AbstractC380560EpH> LIZJ() {
                C381530Eqq c381530Eqq = C381530Eqq.LIZ;
                Intrinsics.checkNotNull(c381530Eqq, "null cannot be cast to non-null type com.ss.android.ugc.aweme.usercenter.internal.model.row.IModelConverter<com.ss.android.ugc.aweme.usercenter.model.IUCModel, com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel, com.ss.android.ugc.aweme.usercenter.internal.db.entity.BaseEntity>");
                return c381530Eqq;
            }

            @Override // X.InterfaceC379740Enx
            public final boolean LIZ() {
                if (((Boolean) UcTableBasicUserV2EnableSettings.LIZ.getValue()).booleanValue() && ABManager.getInstance().getBooleanValue(true, "mate_uc_table_enable", 31744, true)) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC379740Enx
            public final InterfaceC379550Ene<?, ?> LIZIZ(final String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                return new TableStorage<BasicUserV2Model, C381410Eqe>(uid) { // from class: X.0EoP
                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final C380600EpL<AbstractC380810Epg> LJIIJ() {
                        C380210Eoi c380210EoiLIZIZ;
                        Lazy lazy = UserCenterDbStorage.LIZ;
                        String str = this.LIZ;
                        if (UCTable.BASIC_USER_V2.isTableAndUCEnable() && (c380210EoiLIZIZ = UserCenterDbStorage.LIZIZ(str)) != null) {
                            return new C380600EpL<>(c380210EoiLIZIZ.LIZ.LIZLLL(), c380210EoiLIZIZ);
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(UCTable.BASIC_USER_V2, uid);
                        Intrinsics.checkNotNullParameter(uid, "uid");
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final InterfaceC379220En7 LJIIJJI(AbstractC380560EpH abstractC380560EpH) {
                        C381410Eqe e = (C381410Eqe) abstractC380560EpH;
                        Intrinsics.checkNotNullParameter(e, "e");
                        BasicUserV2IdlModel from = C381530Eqq.LJII(e);
                        Intrinsics.checkNotNullParameter(from, "from");
                        BasicUserV2Model basicUserV2Model = new BasicUserV2Model();
                        basicUserV2Model.copyFrom(from);
                        return basicUserV2Model;
                    }
                };
            }
        });
        BASIC_USER_V2 = uCTable5;
        C379440EnT c379440EnT6 = new C379440EnT();
        c379440EnT6.LIZ = true;
        c379440EnT6.LIZIZ = true;
        c379440EnT6.LIZJ = syncRequestType;
        UCTable uCTable6 = new UCTable("FOLLOW", 5, "follow", c379440EnT6, ApiTable.Follow, new InterfaceC379740Enx() { // from class: X.0EoS
            @Override // X.InterfaceC379740Enx
            public final InterfaceC379210En6<InterfaceC379220En7, BaseIdlModel, AbstractC380560EpH> LIZJ() {
                C380510EpC c380510EpC = C380510EpC.LIZ;
                Intrinsics.checkNotNull(c380510EpC, "null cannot be cast to non-null type com.ss.android.ugc.aweme.usercenter.internal.model.row.IModelConverter<com.ss.android.ugc.aweme.usercenter.model.IUCModel, com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel, com.ss.android.ugc.aweme.usercenter.internal.db.entity.BaseEntity>");
                return c380510EpC;
            }

            @Override // X.InterfaceC379740Enx
            public final boolean LIZ() {
                return SettingsManager.getInstance().getBooleanValue("uc_table_follow_enable", false);
            }

            @Override // X.InterfaceC379740Enx
            public final InterfaceC379550Ene<?, ?> LIZIZ(final String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                return new TableStorage<FollowRelationModel, C380520EpD>(uid) { // from class: X.0EoT
                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final C380600EpL<AbstractC380750Epa> LJIIJ() {
                        C380210Eoi c380210EoiLIZIZ;
                        Lazy lazy = UserCenterDbStorage.LIZ;
                        String str = this.LIZ;
                        if (UCTable.FOLLOW.isTableAndUCEnable() && (c380210EoiLIZIZ = UserCenterDbStorage.LIZIZ(str)) != null) {
                            return new C380600EpL<>(c380210EoiLIZIZ.LIZ.LJIIIZ(), c380210EoiLIZIZ);
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(UCTable.FOLLOW, uid);
                        Intrinsics.checkNotNullParameter(uid, "uid");
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final InterfaceC379220En7 LJIIJJI(AbstractC380560EpH abstractC380560EpH) {
                        C380520EpD e = (C380520EpD) abstractC380560EpH;
                        Intrinsics.checkNotNullParameter(e, "e");
                        FollowIdlModel from = C380510EpC.LJII(e);
                        Intrinsics.checkNotNullParameter(from, "from");
                        FollowRelationModel followRelationModel = new FollowRelationModel();
                        followRelationModel.copyFrom(from);
                        return followRelationModel;
                    }
                };
            }
        });
        FOLLOW = uCTable6;
        C379440EnT c379440EnT7 = new C379440EnT();
        c379440EnT7.LIZ = true;
        c379440EnT7.LIZIZ = false;
        c379440EnT7.LIZJ = syncRequestType2;
        c379440EnT7.LJ = 5000;
        UCTable uCTable7 = new UCTable("FAMILIAR_CONFIDENCE", 6, "familiar_confidence", c379440EnT7, ApiTable.FamiliarConfidence, new InterfaceC379740Enx() { // from class: X.0EoL
            @Override // X.InterfaceC379740Enx
            public final InterfaceC379210En6<InterfaceC379220En7, BaseIdlModel, AbstractC380560EpH> LIZJ() {
                C380000EoN c380000EoN = C380000EoN.LIZ;
                Intrinsics.checkNotNull(c380000EoN, "null cannot be cast to non-null type com.ss.android.ugc.aweme.usercenter.internal.model.row.IModelConverter<com.ss.android.ugc.aweme.usercenter.model.IUCModel, com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel, com.ss.android.ugc.aweme.usercenter.internal.db.entity.BaseEntity>");
                return c380000EoN;
            }

            @Override // X.InterfaceC379740Enx
            public final boolean LIZ() {
                if (((Boolean) UcTableFamiliarConfidenceEnableSettings.LIZ.getValue()).booleanValue() && ABManager.getInstance().getBooleanValue(true, "mate_uc_table_enable", 31744, true)) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC379740Enx
            public final InterfaceC379550Ene<?, ?> LIZIZ(final String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                return new TableStorage<FamiliarConfidenceModel, C380400Ep1>(uid) { // from class: X.0EoM
                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final C380600EpL<AbstractC380740EpZ> LJIIJ() {
                        C380210Eoi c380210EoiLIZIZ;
                        Lazy lazy = UserCenterDbStorage.LIZ;
                        String str = this.LIZ;
                        if (UCTable.FAMILIAR_CONFIDENCE.isTableAndUCEnable() && (c380210EoiLIZIZ = UserCenterDbStorage.LIZIZ(str)) != null) {
                            return new C380600EpL<>(c380210EoiLIZIZ.LIZ.LJII(), c380210EoiLIZIZ);
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(UCTable.FAMILIAR_CONFIDENCE, uid);
                        Intrinsics.checkNotNullParameter(uid, "uid");
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final InterfaceC379220En7 LJIIJJI(AbstractC380560EpH abstractC380560EpH) {
                        C380400Ep1 e = (C380400Ep1) abstractC380560EpH;
                        Intrinsics.checkNotNullParameter(e, "e");
                        FamiliarConfidenceIdlModel from = C380000EoN.LJII(e);
                        Intrinsics.checkNotNullParameter(from, "from");
                        FamiliarConfidenceModel familiarConfidenceModel = new FamiliarConfidenceModel();
                        familiarConfidenceModel.copyFrom(from);
                        return familiarConfidenceModel;
                    }
                };
            }
        });
        FAMILIAR_CONFIDENCE = uCTable7;
        C379440EnT c379440EnT8 = new C379440EnT();
        c379440EnT8.LIZ = true;
        c379440EnT8.LIZIZ = false;
        c379440EnT8.LIZJ = syncRequestType;
        UCTable uCTable8 = new UCTable("COLOR_RING", 7, "color_ring", c379440EnT8, ApiTable.ColorRing, new InterfaceC379740Enx() { // from class: X.0EoH
            @Override // X.InterfaceC379740Enx
            public final InterfaceC379210En6<InterfaceC379220En7, BaseIdlModel, AbstractC380560EpH> LIZJ() {
                C381490Eqm c381490Eqm = C381490Eqm.LIZ;
                Intrinsics.checkNotNull(c381490Eqm, "null cannot be cast to non-null type com.ss.android.ugc.aweme.usercenter.internal.model.row.IModelConverter<com.ss.android.ugc.aweme.usercenter.model.IUCModel, com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel, com.ss.android.ugc.aweme.usercenter.internal.db.entity.BaseEntity>");
                return c381490Eqm;
            }

            @Override // X.InterfaceC379740Enx
            public final boolean LIZ() {
                Lazy lazy = UcTableColorRingEnableExperiments.LIZ;
                return ((Boolean) UcTableColorRingEnableExperiments.LIZ.getValue()).booleanValue();
            }

            @Override // X.InterfaceC379740Enx
            public final InterfaceC379550Ene<?, ?> LIZIZ(final String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                return new TableStorage<ColorRingModel, C381460Eqj>(uid) { // from class: X.0EoK
                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final C380600EpL<? extends IBaseDao<C381460Eqj>> LJIIJ() {
                        C380210Eoi c380210EoiLIZIZ;
                        Lazy lazy = UserCenterDbStorage.LIZ;
                        String str = this.LIZ;
                        if (UCTable.COLOR_RING.isTableAndUCEnable() && (c380210EoiLIZIZ = UserCenterDbStorage.LIZIZ(str)) != null) {
                            return new C380600EpL<>(c380210EoiLIZIZ.LIZ.LJI(), c380210EoiLIZIZ);
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(UCTable.COLOR_RING, uid);
                        Intrinsics.checkNotNullParameter(uid, "uid");
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final InterfaceC379220En7 LJIIJJI(AbstractC380560EpH abstractC380560EpH) {
                        C381460Eqj e = (C381460Eqj) abstractC380560EpH;
                        Intrinsics.checkNotNullParameter(e, "e");
                        return C381490Eqm.LJIIIIZZ(C381490Eqm.LJII(e));
                    }
                };
            }
        });
        COLOR_RING = uCTable8;
        C379440EnT c379440EnT9 = new C379440EnT();
        c379440EnT9.LIZ = true;
        c379440EnT9.LIZIZ = true;
        c379440EnT9.LIZJ = syncRequestType;
        UCTable uCTable9 = new UCTable("CLOSE_FRIEND", 8, "close_friend", c379440EnT9, ApiTable.CloseFriend, new InterfaceC379740Enx() { // from class: X.0EoQ
            @Override // X.InterfaceC379740Enx
            public final InterfaceC379210En6<InterfaceC379220En7, BaseIdlModel, AbstractC380560EpH> LIZJ() {
                C381430Eqg c381430Eqg = C381430Eqg.LIZ;
                Intrinsics.checkNotNull(c381430Eqg, "null cannot be cast to non-null type com.ss.android.ugc.aweme.usercenter.internal.model.row.IModelConverter<com.ss.android.ugc.aweme.usercenter.model.IUCModel, com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel, com.ss.android.ugc.aweme.usercenter.internal.db.entity.BaseEntity>");
                return c381430Eqg;
            }

            @Override // X.InterfaceC379740Enx
            public final boolean LIZ() {
                return ((Boolean) UcTableCloseFriendEnableSettings.LIZ.getValue()).booleanValue();
            }

            @Override // X.InterfaceC379740Enx
            public final InterfaceC379550Ene<?, ?> LIZIZ(final String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                return new TableStorage<CloseFriendModel, C381420Eqf>(uid) { // from class: X.0EoR
                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final C380600EpL<AbstractC380780Epd> LJIIJ() {
                        C380210Eoi c380210EoiLIZIZ;
                        Lazy lazy = UserCenterDbStorage.LIZ;
                        String str = this.LIZ;
                        if (UCTable.CLOSE_FRIEND.isTableAndUCEnable() && (c380210EoiLIZIZ = UserCenterDbStorage.LIZIZ(str)) != null) {
                            return new C380600EpL<>(c380210EoiLIZIZ.LIZ.LJFF(), c380210EoiLIZIZ);
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(UCTable.CLOSE_FRIEND, uid);
                        Intrinsics.checkNotNullParameter(uid, "uid");
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final InterfaceC379220En7 LJIIJJI(AbstractC380560EpH abstractC380560EpH) {
                        C381420Eqf e = (C381420Eqf) abstractC380560EpH;
                        Intrinsics.checkNotNullParameter(e, "e");
                        CloseFriendIdlModel from = C381430Eqg.LJII(e);
                        Intrinsics.checkNotNullParameter(from, "from");
                        CloseFriendModel closeFriendModel = new CloseFriendModel();
                        closeFriendModel.copyFrom(from);
                        return closeFriendModel;
                    }
                };
            }
        });
        CLOSE_FRIEND = uCTable9;
        C379440EnT c379440EnT10 = new C379440EnT();
        c379440EnT10.LIZ = true;
        c379440EnT10.LIZIZ = false;
        c379440EnT10.LIZJ = syncRequestType2;
        c379440EnT10.LJ = 100;
        UCTable uCTable10 = new UCTable("BLOCK", 9, "block", c379440EnT10, ApiTable.Block, new InterfaceC379740Enx() { // from class: X.0EoV
            @Override // X.InterfaceC379740Enx
            public final InterfaceC379210En6<InterfaceC379220En7, BaseIdlModel, AbstractC380560EpH> LIZJ() {
                C380090EoW c380090EoW = C380090EoW.LIZ;
                Intrinsics.checkNotNull(c380090EoW, "null cannot be cast to non-null type com.ss.android.ugc.aweme.usercenter.internal.model.row.IModelConverter<com.ss.android.ugc.aweme.usercenter.model.IUCModel, com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel, com.ss.android.ugc.aweme.usercenter.internal.db.entity.BaseEntity>");
                return c380090EoW;
            }

            @Override // X.InterfaceC379740Enx
            public final boolean LIZ() {
                Lazy lazy = UcTableBlockEnableSettings.LIZ;
                return ((Boolean) UcTableBlockEnableSettings.LIZ.getValue()).booleanValue();
            }

            @Override // X.InterfaceC379740Enx
            public final InterfaceC379550Ene<?, ?> LIZIZ(final String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                return new TableStorage<BlockModel, C380420Ep3>(uid) { // from class: X.0EoX
                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final C380600EpL<? extends IBaseDao<C380420Ep3>> LJIIJ() {
                        C380210Eoi c380210EoiLIZIZ;
                        Lazy lazy = UserCenterDbStorage.LIZ;
                        String str = this.LIZ;
                        if (UCTable.BLOCK.isTableAndUCEnable() && (c380210EoiLIZIZ = UserCenterDbStorage.LIZIZ(str)) != null) {
                            return new C380600EpL<>(c380210EoiLIZIZ.LIZ.LJ(), c380210EoiLIZIZ);
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(UCTable.BLOCK, uid);
                        Intrinsics.checkNotNullParameter(uid, "uid");
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final InterfaceC379220En7 LJIIJJI(AbstractC380560EpH abstractC380560EpH) {
                        C380420Ep3 e = (C380420Ep3) abstractC380560EpH;
                        Intrinsics.checkNotNullParameter(e, "e");
                        PrivacyIdlModel privacyIdlModel = new PrivacyIdlModel();
                        privacyIdlModel.setOriginUid(e.LIZLLL);
                        BlockModel blockModel = new BlockModel();
                        blockModel.setOriginUid(privacyIdlModel.getOriginUid());
                        return blockModel;
                    }
                };
            }
        });
        BLOCK = uCTable10;
        C379440EnT c379440EnT11 = new C379440EnT();
        c379440EnT11.LIZ = true;
        c379440EnT11.LIZIZ = false;
        c379440EnT11.LIZJ = syncRequestType2;
        c379440EnT11.LIZLLL = true;
        c379440EnT11.LJ = 100;
        UCTable uCTable11 = new UCTable("REVERSE_BLOCK", 10, "reverse_block", c379440EnT11, ApiTable.ReverseBlock, new InterfaceC379740Enx() { // from class: X.0Eom
            @Override // X.InterfaceC379740Enx
            public final InterfaceC379210En6<InterfaceC379220En7, BaseIdlModel, AbstractC380560EpH> LIZJ() {
                C380160Eod c380160Eod = C380160Eod.LIZ;
                Intrinsics.checkNotNull(c380160Eod, "null cannot be cast to non-null type com.ss.android.ugc.aweme.usercenter.internal.model.row.IModelConverter<com.ss.android.ugc.aweme.usercenter.model.IUCModel, com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel, com.ss.android.ugc.aweme.usercenter.internal.db.entity.BaseEntity>");
                return c380160Eod;
            }

            @Override // X.InterfaceC379740Enx
            public final boolean LIZ() {
                Lazy lazy = UcTableReverseBlockEnableSettings.LIZ;
                return ((Boolean) UcTableReverseBlockEnableSettings.LIZ.getValue()).booleanValue();
            }

            @Override // X.InterfaceC379740Enx
            public final InterfaceC379550Ene<?, ?> LIZIZ(String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                return new TableStorage<ReverseBlockModel, C380380Eoz>(uid) { // from class: X.0Eob
                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final C380600EpL<? extends IBaseDao<C380380Eoz>> LJIIJ() {
                        C380210Eoi c380210EoiLIZIZ;
                        Lazy lazy = UserCenterDbStorage.LIZ;
                        String str = this.LIZ;
                        if (UCTable.REVERSE_BLOCK.isTableAndUCEnable() && (c380210EoiLIZIZ = UserCenterDbStorage.LIZIZ(str)) != null) {
                            return new C380600EpL<>(c380210EoiLIZIZ.LIZ.LJIILJJIL(), c380210EoiLIZIZ);
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(UCTable.REVERSE_BLOCK, uid);
                        Intrinsics.checkNotNullParameter(uid, "uid");
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final InterfaceC379220En7 LJIIJJI(AbstractC380560EpH abstractC380560EpH) {
                        C380380Eoz e = (C380380Eoz) abstractC380560EpH;
                        Intrinsics.checkNotNullParameter(e, "e");
                        return C380160Eod.LJIIIIZZ(C380160Eod.LJII(e));
                    }
                };
            }
        });
        REVERSE_BLOCK = uCTable11;
        C379440EnT c379440EnT12 = new C379440EnT();
        c379440EnT12.LIZ = true;
        c379440EnT12.LIZIZ = false;
        c379440EnT12.LIZJ = syncRequestType2;
        c379440EnT12.LJ = 100;
        UCTable uCTable12 = new UCTable("NOT_SHOW", 11, "not_show", c379440EnT12, ApiTable.NotShow, new InterfaceC379740Enx() { // from class: X.0Eol
            @Override // X.InterfaceC379740Enx
            public final InterfaceC379210En6<InterfaceC379220En7, BaseIdlModel, AbstractC380560EpH> LIZJ() {
                C380220Eoj c380220Eoj = C380220Eoj.LIZ;
                Intrinsics.checkNotNull(c380220Eoj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.usercenter.internal.model.row.IModelConverter<com.ss.android.ugc.aweme.usercenter.model.IUCModel, com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel, com.ss.android.ugc.aweme.usercenter.internal.db.entity.BaseEntity>");
                return c380220Eoj;
            }

            @Override // X.InterfaceC379740Enx
            public final boolean LIZ() {
                Lazy lazy = UcTableNotShowEnableSettings.LIZ;
                return ((Boolean) UcTableNotShowEnableSettings.LIZ.getValue()).booleanValue();
            }

            @Override // X.InterfaceC379740Enx
            public final InterfaceC379550Ene<?, ?> LIZIZ(String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                return new TableStorage<NotShowModel, C380440Ep5>(uid) { // from class: X.0Eoa
                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final C380600EpL<? extends IBaseDao<C380440Ep5>> LJIIJ() {
                        C380210Eoi c380210EoiLIZIZ;
                        Lazy lazy = UserCenterDbStorage.LIZ;
                        String str = this.LIZ;
                        if (UCTable.NOT_SHOW.isTableAndUCEnable() && (c380210EoiLIZIZ = UserCenterDbStorage.LIZIZ(str)) != null) {
                            return new C380600EpL<>(c380210EoiLIZIZ.LIZ.LJIILIIL(), c380210EoiLIZIZ);
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(UCTable.NOT_SHOW, uid);
                        Intrinsics.checkNotNullParameter(uid, "uid");
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final InterfaceC379220En7 LJIIJJI(AbstractC380560EpH abstractC380560EpH) {
                        C380440Ep5 e = (C380440Ep5) abstractC380560EpH;
                        Intrinsics.checkNotNullParameter(e, "e");
                        PrivacyIdlModel privacyIdlModel = new PrivacyIdlModel();
                        privacyIdlModel.setOriginUid(e.LIZLLL);
                        NotShowModel notShowModel = new NotShowModel();
                        notShowModel.setOriginUid(privacyIdlModel.getOriginUid());
                        return notShowModel;
                    }
                };
            }
        });
        NOT_SHOW = uCTable12;
        C379440EnT c379440EnT13 = new C379440EnT();
        c379440EnT13.LIZ = true;
        c379440EnT13.LIZIZ = false;
        c379440EnT13.LIZJ = syncRequestType2;
        c379440EnT13.LJ = 100;
        UCTable uCTable13 = new UCTable("NOT_OTHER_SHOW", 12, "not_other_show", c379440EnT13, ApiTable.NotOtherShow, new InterfaceC379740Enx() { // from class: X.0Eok
            @Override // X.InterfaceC379740Enx
            public final InterfaceC379210En6<InterfaceC379220En7, BaseIdlModel, AbstractC380560EpH> LIZJ() {
                C380110EoY c380110EoY = C380110EoY.LIZ;
                Intrinsics.checkNotNull(c380110EoY, "null cannot be cast to non-null type com.ss.android.ugc.aweme.usercenter.internal.model.row.IModelConverter<com.ss.android.ugc.aweme.usercenter.model.IUCModel, com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel, com.ss.android.ugc.aweme.usercenter.internal.db.entity.BaseEntity>");
                return c380110EoY;
            }

            @Override // X.InterfaceC379740Enx
            public final boolean LIZ() {
                Lazy lazy = UcTableNotOtherShowEnableSettings.LIZ;
                return ((Boolean) UcTableNotOtherShowEnableSettings.LIZ.getValue()).booleanValue();
            }

            @Override // X.InterfaceC379740Enx
            public final InterfaceC379550Ene<?, ?> LIZIZ(String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                return new TableStorage<NotOtherShowModel, C380430Ep4>(uid) { // from class: X.0EoZ
                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final C380600EpL<? extends IBaseDao<C380430Ep4>> LJIIJ() {
                        C380210Eoi c380210EoiLIZIZ;
                        Lazy lazy = UserCenterDbStorage.LIZ;
                        String str = this.LIZ;
                        if (UCTable.NOT_OTHER_SHOW.isTableAndUCEnable() && (c380210EoiLIZIZ = UserCenterDbStorage.LIZIZ(str)) != null) {
                            return new C380600EpL<>(c380210EoiLIZIZ.LIZ.LJIIL(), c380210EoiLIZIZ);
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(UCTable.NOT_OTHER_SHOW, uid);
                        Intrinsics.checkNotNullParameter(uid, "uid");
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final InterfaceC379220En7 LJIIJJI(AbstractC380560EpH abstractC380560EpH) {
                        C380430Ep4 e = (C380430Ep4) abstractC380560EpH;
                        Intrinsics.checkNotNullParameter(e, "e");
                        PrivacyIdlModel privacyIdlModel = new PrivacyIdlModel();
                        privacyIdlModel.setOriginUid(e.LIZLLL);
                        NotOtherShowModel notOtherShowModel = new NotOtherShowModel();
                        notOtherShowModel.setOriginUid(privacyIdlModel.getOriginUid());
                        return notOtherShowModel;
                    }
                };
            }
        });
        NOT_OTHER_SHOW = uCTable13;
        C379440EnT c379440EnT14 = new C379440EnT();
        c379440EnT14.LIZ = true;
        c379440EnT14.LIZIZ = false;
        c379440EnT14.LIZJ = syncRequestType2;
        c379440EnT14.LIZLLL = true;
        c379440EnT14.LJ = 100;
        UCTable uCTable14 = new UCTable("REVERSE_NOT_OTHER_SHOW", 13, "reverse_not_other_show", c379440EnT14, ApiTable.ReverseNotOtherShow, new InterfaceC379740Enx() { // from class: X.0Eon
            @Override // X.InterfaceC379740Enx
            public final InterfaceC379210En6<InterfaceC379220En7, BaseIdlModel, AbstractC380560EpH> LIZJ() {
                C380170Eoe c380170Eoe = C380170Eoe.LIZ;
                Intrinsics.checkNotNull(c380170Eoe, "null cannot be cast to non-null type com.ss.android.ugc.aweme.usercenter.internal.model.row.IModelConverter<com.ss.android.ugc.aweme.usercenter.model.IUCModel, com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel, com.ss.android.ugc.aweme.usercenter.internal.db.entity.BaseEntity>");
                return c380170Eoe;
            }

            @Override // X.InterfaceC379740Enx
            public final boolean LIZ() {
                Lazy lazy = UcTableReverseNotOtherShowEnableSettings.LIZ;
                return ((Boolean) UcTableReverseNotOtherShowEnableSettings.LIZ.getValue()).booleanValue();
            }

            @Override // X.InterfaceC379740Enx
            public final InterfaceC379550Ene<?, ?> LIZIZ(String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                return new TableStorage<ReverseNotOtherShowModel, C380390Ep0>(uid) { // from class: X.0Eoc
                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final C380600EpL<? extends IBaseDao<C380390Ep0>> LJIIJ() {
                        C380210Eoi c380210EoiLIZIZ;
                        Lazy lazy = UserCenterDbStorage.LIZ;
                        String str = this.LIZ;
                        if (UCTable.REVERSE_NOT_OTHER_SHOW.isTableAndUCEnable() && (c380210EoiLIZIZ = UserCenterDbStorage.LIZIZ(str)) != null) {
                            return new C380600EpL<>(c380210EoiLIZIZ.LIZ.LJIILL(), c380210EoiLIZIZ);
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(UCTable.REVERSE_NOT_OTHER_SHOW, uid);
                        Intrinsics.checkNotNullParameter(uid, "uid");
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage
                    public final InterfaceC379220En7 LJIIJJI(AbstractC380560EpH abstractC380560EpH) {
                        C380390Ep0 e = (C380390Ep0) abstractC380560EpH;
                        Intrinsics.checkNotNullParameter(e, "e");
                        return C380170Eoe.LJIIIIZZ(C380170Eoe.LJII(e));
                    }
                };
            }
        });
        REVERSE_NOT_OTHER_SHOW = uCTable14;
        UCTable[] uCTableArr = {uCTable, uCTable2, uCTable3, uCTable4, uCTable5, uCTable6, uCTable7, uCTable8, uCTable9, uCTable10, uCTable11, uCTable12, uCTable13, uCTable14};
        $VALUES = uCTableArr;
        $ENTRIES = EnumEntriesKt.enumEntries(uCTableArr);
        Companion = new C376460Eif();
    }

    public static UCTable valueOf(String str) {
        return (UCTable) Enum.valueOf(UCTable.class, str);
    }

    public UCTable(String str, int i, String str2, C379440EnT c379440EnT, ApiTable apiTable, InterfaceC379740Enx interfaceC379740Enx) {
        this.idlTableName = str2;
        this.config = c379440EnT;
        this.apiTable = apiTable;
        this.delegate = interfaceC379740Enx;
    }
}
