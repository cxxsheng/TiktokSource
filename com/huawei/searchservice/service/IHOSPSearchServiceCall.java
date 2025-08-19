package com.huawei.searchservice.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.SharedMemory;
import androidx.core.view.MotionEventCompat;
import com.huawei.nb.searchmanager.callback.IIndexChangeCallback;
import com.huawei.nb.searchmanager.client.ISearchSession;
import com.huawei.nb.searchmanager.client.model.IndexData;
import com.huawei.nb.searchmanager.client.model.IndexForm;
import com.huawei.nb.searchmanager.client.model.SearchableEntity;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public interface IHOSPSearchServiceCall extends IInterface {

    public static class Default implements IHOSPSearchServiceCall {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public ISearchSession beginSearch(String str, String str2, String str3) {
            return null;
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public int clearIndex(String str, String str2, Map map, String str3) {
            return 0;
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public int clearIndexForm(String str, String str2) {
            return 0;
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public List<IndexData> delete(String str, String str2, List<IndexData> list, String str3) {
            return null;
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public int deleteByQuery(String str, String str2, String str3, String str4) {
            return 0;
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public List<String> deleteByTerm(String str, String str2, String str3, List<String> list, String str4) {
            return null;
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public int deleteLarge(String str, String str2, SharedMemory sharedMemory, SharedMemory sharedMemory2, String str3) {
            return 0;
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public void endSearch(String str, String str2, ISearchSession iSearchSession, String str3) {
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public List<IndexForm> getIndexForm(String str, String str2) {
            return null;
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public int getIndexFormVersion(String str, String str2) {
            return 0;
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public SearchableEntity getSearchableEntity(String str, String str2) {
            return null;
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public List<SearchableEntity> getSearchableEntityList(String str) {
            return null;
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public List<IndexData> insert(String str, String str2, List<IndexData> list, String str3) {
            return null;
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public int insertLarge(String str, String str2, SharedMemory sharedMemory, SharedMemory sharedMemory2, String str3) {
            return 0;
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public void registerClientDeathBinder(IBinder iBinder, String str) {
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public void registerIndexChangeListener(String str, String str2, IIndexChangeCallback iIndexChangeCallback, String str3) {
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public int setIndexForm(String str, int i, List<IndexForm> list, String str2) {
            return 0;
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public int setIndexFormSchema(String str, int i, List<IndexForm> list, int i2, String str2) {
            return 0;
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public int setSearchableEntity(SearchableEntity searchableEntity, String str) {
            return 0;
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public void unRegisterClientDeathBinder(IBinder iBinder, String str) {
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public void unRegisterIndexChangeListener(String str, String str2, IIndexChangeCallback iIndexChangeCallback, String str3) {
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public List<IndexData> update(String str, String str2, List<IndexData> list, String str3) {
            return null;
        }

        @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
        public int updateLarge(String str, String str2, SharedMemory sharedMemory, SharedMemory sharedMemory2, String str3) {
            return 0;
        }
    }

    public static abstract class Stub extends Binder implements IHOSPSearchServiceCall {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static class Proxy implements IHOSPSearchServiceCall {
            public static IHOSPSearchServiceCall sDefaultImpl;
            public IBinder mRemote;

            public String getInterfaceDescriptor() {
                return "com.huawei.searchservice.service.IHOSPSearchServiceCall";
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public List<SearchableEntity> getSearchableEntityList(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(19, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSearchableEntityList(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(SearchableEntity.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public int clearIndexForm(String str, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().clearIndexForm(str, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public List<IndexForm> getIndexForm(String str, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getIndexForm(str, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(IndexForm.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public int getIndexFormVersion(String str, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getIndexFormVersion(str, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public SearchableEntity getSearchableEntity(String str, String str2) {
                SearchableEntity searchableEntityCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(18, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSearchableEntity(str, str2);
                    }
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        searchableEntityCreateFromParcel = SearchableEntity.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        searchableEntityCreateFromParcel = null;
                    }
                    return searchableEntityCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public void registerClientDeathBinder(IBinder iBinder, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(15, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().registerClientDeathBinder(iBinder, str);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public int setSearchableEntity(SearchableEntity searchableEntity, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    if (searchableEntity != null) {
                        parcelObtain.writeInt(1);
                        searchableEntity.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(17, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().setSearchableEntity(searchableEntity, str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public void unRegisterClientDeathBinder(IBinder iBinder, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(16, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().unRegisterClientDeathBinder(iBinder, str);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public ISearchSession beginSearch(String str, String str2, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    if (!this.mRemote.transact(11, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().beginSearch(str, str2, str3);
                    }
                    parcelObtain2.readException();
                    return ISearchSession.Stub.asInterface(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public int clearIndex(String str, String str2, Map map, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeMap(map);
                    parcelObtain.writeString(str3);
                    if (!this.mRemote.transact(10, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().clearIndex(str, str2, map, str3);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public List<IndexData> delete(String str, String str2, List<IndexData> list, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeTypedList(list);
                    parcelObtain.writeString(str3);
                    if (!this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().delete(str, str2, list, str3);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(IndexData.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public int deleteByQuery(String str, String str2, String str3, String str4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    if (!this.mRemote.transact(9, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().deleteByQuery(str, str2, str3, str4);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public void endSearch(String str, String str2, ISearchSession iSearchSession, String str3) {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (iSearchSession == null) {
                        iBinderAsBinder = null;
                    } else {
                        iBinderAsBinder = iSearchSession.asBinder();
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    parcelObtain.writeString(str3);
                    if (!this.mRemote.transact(12, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().endSearch(str, str2, iSearchSession, str3);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public List<IndexData> insert(String str, String str2, List<IndexData> list, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeTypedList(list);
                    parcelObtain.writeString(str3);
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().insert(str, str2, list, str3);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(IndexData.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public void registerIndexChangeListener(String str, String str2, IIndexChangeCallback iIndexChangeCallback, String str3) {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (iIndexChangeCallback == null) {
                        iBinderAsBinder = null;
                    } else {
                        iBinderAsBinder = iIndexChangeCallback.asBinder();
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    parcelObtain.writeString(str3);
                    if (!this.mRemote.transact(13, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().registerIndexChangeListener(str, str2, iIndexChangeCallback, str3);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public int setIndexForm(String str, int i, List<IndexForm> list, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedList(list);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().setIndexForm(str, i, list, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public void unRegisterIndexChangeListener(String str, String str2, IIndexChangeCallback iIndexChangeCallback, String str3) {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (iIndexChangeCallback == null) {
                        iBinderAsBinder = null;
                    } else {
                        iBinderAsBinder = iIndexChangeCallback.asBinder();
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    parcelObtain.writeString(str3);
                    if (!this.mRemote.transact(14, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().unRegisterIndexChangeListener(str, str2, iIndexChangeCallback, str3);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public List<IndexData> update(String str, String str2, List<IndexData> list, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeTypedList(list);
                    parcelObtain.writeString(str3);
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().update(str, str2, list, str3);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(IndexData.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public List<String> deleteByTerm(String str, String str2, String str3, List<String> list, String str4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeStringList(list);
                    parcelObtain.writeString(str4);
                    if (!this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().deleteByTerm(str, str2, str3, list, str4);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArrayList();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public int deleteLarge(String str, String str2, SharedMemory sharedMemory, SharedMemory sharedMemory2, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (sharedMemory != null) {
                        parcelObtain.writeInt(1);
                        sharedMemory.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (sharedMemory2 != null) {
                        parcelObtain.writeInt(1);
                        sharedMemory2.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str3);
                    if (!this.mRemote.transact(22, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().deleteLarge(str, str2, sharedMemory, sharedMemory2, str3);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public int insertLarge(String str, String str2, SharedMemory sharedMemory, SharedMemory sharedMemory2, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (sharedMemory != null) {
                        parcelObtain.writeInt(1);
                        sharedMemory.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (sharedMemory2 != null) {
                        parcelObtain.writeInt(1);
                        sharedMemory2.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str3);
                    if (!this.mRemote.transact(20, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().insertLarge(str, str2, sharedMemory, sharedMemory2, str3);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public int setIndexFormSchema(String str, int i, List<IndexForm> list, int i2, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedList(list);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(23, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().setIndexFormSchema(str, i, list, i2, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.searchservice.service.IHOSPSearchServiceCall
            public int updateLarge(String str, String str2, SharedMemory sharedMemory, SharedMemory sharedMemory2, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (sharedMemory != null) {
                        parcelObtain.writeInt(1);
                        sharedMemory.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (sharedMemory2 != null) {
                        parcelObtain.writeInt(1);
                        sharedMemory2.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str3);
                    if (!this.mRemote.transact(21, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().updateLarge(str, str2, sharedMemory, sharedMemory2, str3);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static IHOSPSearchServiceCall getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public Stub() {
            attachInterface(this, "com.huawei.searchservice.service.IHOSPSearchServiceCall");
        }

        public static IHOSPSearchServiceCall asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IHOSPSearchServiceCall)) {
                return (IHOSPSearchServiceCall) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        public static boolean setDefaultImpl(IHOSPSearchServiceCall iHOSPSearchServiceCall) {
            if (Proxy.sDefaultImpl == null) {
                if (iHOSPSearchServiceCall != null) {
                    Proxy.sDefaultImpl = iHOSPSearchServiceCall;
                    return true;
                }
                return false;
            }
            throw new IllegalStateException("setDefaultImpl() called twice");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            SharedMemory sharedMemory;
            SharedMemory sharedMemory2;
            SharedMemory sharedMemory3;
            if (i != 1598968902) {
                IBinder iBinderAsBinder = null;
                SharedMemory sharedMemory4 = null;
                SharedMemory sharedMemory5 = null;
                SharedMemory sharedMemory6 = null;
                SearchableEntity searchableEntityCreateFromParcel = null;
                switch (i) {
                    case 1:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        int indexForm = setIndexForm(parcel.readString(), parcel.readInt(), parcel.createTypedArrayList(IndexForm.CREATOR), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(indexForm);
                        return true;
                    case 2:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        List<IndexForm> indexForm2 = getIndexForm(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeTypedList(indexForm2);
                        return true;
                    case 3:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        int indexFormVersion = getIndexFormVersion(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(indexFormVersion);
                        return true;
                    case 4:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        int iClearIndexForm = clearIndexForm(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(iClearIndexForm);
                        return true;
                    case 5:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        List<IndexData> listInsert = insert(parcel.readString(), parcel.readString(), parcel.createTypedArrayList(IndexData.CREATOR), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeTypedList(listInsert);
                        return true;
                    case 6:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        List<IndexData> listUpdate = update(parcel.readString(), parcel.readString(), parcel.createTypedArrayList(IndexData.CREATOR), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeTypedList(listUpdate);
                        return true;
                    case 7:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        List<IndexData> listDelete = delete(parcel.readString(), parcel.readString(), parcel.createTypedArrayList(IndexData.CREATOR), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeTypedList(listDelete);
                        return true;
                    case 8:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        List<String> listDeleteByTerm = deleteByTerm(parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeStringList(listDeleteByTerm);
                        return true;
                    case 9:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        int iDeleteByQuery = deleteByQuery(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(iDeleteByQuery);
                        return true;
                    case 10:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        int iClearIndex = clearIndex(parcel.readString(), parcel.readString(), parcel.readHashMap(getClass().getClassLoader()), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(iClearIndex);
                        return true;
                    case 11:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        ISearchSession iSearchSessionBeginSearch = beginSearch(parcel.readString(), parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        if (iSearchSessionBeginSearch != null) {
                            iBinderAsBinder = iSearchSessionBeginSearch.asBinder();
                        }
                        parcel2.writeStrongBinder(iBinderAsBinder);
                        return true;
                    case 12:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        endSearch(parcel.readString(), parcel.readString(), ISearchSession.Stub.asInterface(parcel.readStrongBinder()), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 13:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        registerIndexChangeListener(parcel.readString(), parcel.readString(), IIndexChangeCallback.Stub.asInterface(parcel.readStrongBinder()), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 14:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        unRegisterIndexChangeListener(parcel.readString(), parcel.readString(), IIndexChangeCallback.Stub.asInterface(parcel.readStrongBinder()), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 15:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        registerClientDeathBinder(parcel.readStrongBinder(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 16:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        unRegisterClientDeathBinder(parcel.readStrongBinder(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        if (parcel.readInt() != 0) {
                            searchableEntityCreateFromParcel = SearchableEntity.CREATOR.createFromParcel(parcel);
                        }
                        int searchableEntity = setSearchableEntity(searchableEntityCreateFromParcel, parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(searchableEntity);
                        return true;
                    case 18:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        SearchableEntity searchableEntity2 = getSearchableEntity(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        if (searchableEntity2 != null) {
                            parcel2.writeInt(1);
                            searchableEntity2.writeToParcel(parcel2, 1);
                            return true;
                        }
                        parcel2.writeInt(0);
                        return true;
                    case 19:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        List<SearchableEntity> searchableEntityList = getSearchableEntityList(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeTypedList(searchableEntityList);
                        return true;
                    case 20:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        String string = parcel.readString();
                        String string2 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            sharedMemory = (SharedMemory) SharedMemory.CREATOR.createFromParcel(parcel);
                        } else {
                            sharedMemory = null;
                        }
                        if (parcel.readInt() != 0) {
                            sharedMemory6 = (SharedMemory) SharedMemory.CREATOR.createFromParcel(parcel);
                        }
                        int iInsertLarge = insertLarge(string, string2, sharedMemory, sharedMemory6, parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(iInsertLarge);
                        return true;
                    case 21:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        String string3 = parcel.readString();
                        String string4 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            sharedMemory2 = (SharedMemory) SharedMemory.CREATOR.createFromParcel(parcel);
                        } else {
                            sharedMemory2 = null;
                        }
                        if (parcel.readInt() != 0) {
                            sharedMemory5 = (SharedMemory) SharedMemory.CREATOR.createFromParcel(parcel);
                        }
                        int iUpdateLarge = updateLarge(string3, string4, sharedMemory2, sharedMemory5, parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(iUpdateLarge);
                        return true;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        String string5 = parcel.readString();
                        String string6 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            sharedMemory3 = (SharedMemory) SharedMemory.CREATOR.createFromParcel(parcel);
                        } else {
                            sharedMemory3 = null;
                        }
                        if (parcel.readInt() != 0) {
                            sharedMemory4 = (SharedMemory) SharedMemory.CREATOR.createFromParcel(parcel);
                        }
                        int iDeleteLarge = deleteLarge(string5, string6, sharedMemory3, sharedMemory4, parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(iDeleteLarge);
                        return true;
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        parcel.enforceInterface("com.huawei.searchservice.service.IHOSPSearchServiceCall");
                        int indexFormSchema = setIndexFormSchema(parcel.readString(), parcel.readInt(), parcel.createTypedArrayList(IndexForm.CREATOR), parcel.readInt(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(indexFormSchema);
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
            }
            parcel2.writeString("com.huawei.searchservice.service.IHOSPSearchServiceCall");
            return true;
        }
    }

    ISearchSession beginSearch(String str, String str2, String str3);

    int clearIndex(String str, String str2, Map map, String str3);

    int clearIndexForm(String str, String str2);

    List<IndexData> delete(String str, String str2, List<IndexData> list, String str3);

    int deleteByQuery(String str, String str2, String str3, String str4);

    List<String> deleteByTerm(String str, String str2, String str3, List<String> list, String str4);

    int deleteLarge(String str, String str2, SharedMemory sharedMemory, SharedMemory sharedMemory2, String str3);

    void endSearch(String str, String str2, ISearchSession iSearchSession, String str3);

    List<IndexForm> getIndexForm(String str, String str2);

    int getIndexFormVersion(String str, String str2);

    SearchableEntity getSearchableEntity(String str, String str2);

    List<SearchableEntity> getSearchableEntityList(String str);

    List<IndexData> insert(String str, String str2, List<IndexData> list, String str3);

    int insertLarge(String str, String str2, SharedMemory sharedMemory, SharedMemory sharedMemory2, String str3);

    void registerClientDeathBinder(IBinder iBinder, String str);

    void registerIndexChangeListener(String str, String str2, IIndexChangeCallback iIndexChangeCallback, String str3);

    int setIndexForm(String str, int i, List<IndexForm> list, String str2);

    int setIndexFormSchema(String str, int i, List<IndexForm> list, int i2, String str2);

    int setSearchableEntity(SearchableEntity searchableEntity, String str);

    void unRegisterClientDeathBinder(IBinder iBinder, String str);

    void unRegisterIndexChangeListener(String str, String str2, IIndexChangeCallback iIndexChangeCallback, String str3);

    List<IndexData> update(String str, String str2, List<IndexData> list, String str3);

    int updateLarge(String str, String str2, SharedMemory sharedMemory, SharedMemory sharedMemory2, String str3);
}
