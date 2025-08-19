package com.huawei.nb.searchmanager.client;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.SharedMemory;
import com.huawei.nb.searchmanager.client.model.IndexData;
import com.huawei.nb.searchmanager.client.model.Recommendation;
import com.huawei.nb.searchmanager.client.model.Token;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes46.dex */
public interface ISearchSession extends IInterface {

    public static class Default implements ISearchSession {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.huawei.nb.searchmanager.client.ISearchSession
        public Map coverSearch(String str, List<String> list, int i) {
            return null;
        }

        @Override // com.huawei.nb.searchmanager.client.ISearchSession
        public Map coverSearchWithTimeout(String str, List<String> list, int i, long j) {
            return null;
        }

        @Override // com.huawei.nb.searchmanager.client.ISearchSession
        public List<Recommendation> coverSearchWithTopDoc(String str, List<String> list, int i, int i2) {
            return null;
        }

        @Override // com.huawei.nb.searchmanager.client.ISearchSession
        public int getSearchHitCount(String str) {
            return 0;
        }

        @Override // com.huawei.nb.searchmanager.client.ISearchSession
        public int getSearchHitCountWithTimeout(String str, long j) {
            return 0;
        }

        @Override // com.huawei.nb.searchmanager.client.ISearchSession
        public List<String> getTopFieldValues(String str, int i) {
            return null;
        }

        @Override // com.huawei.nb.searchmanager.client.ISearchSession
        public List<String> getTopFieldValuesWithTimeout(String str, int i, long j) {
            return null;
        }

        @Override // com.huawei.nb.searchmanager.client.ISearchSession
        public List<Recommendation> groupSearch(String str, int i) {
            return null;
        }

        @Override // com.huawei.nb.searchmanager.client.ISearchSession
        public List<Recommendation> groupSearchWithTimeout(String str, int i, long j) {
            return null;
        }

        @Override // com.huawei.nb.searchmanager.client.ISearchSession
        public List<Recommendation> groupTimeline(String str, String str2, Token token) {
            return null;
        }

        @Override // com.huawei.nb.searchmanager.client.ISearchSession
        public List<Recommendation> groupTimelineWithTimeout(String str, String str2, Token token, long j) {
            return null;
        }

        @Override // com.huawei.nb.searchmanager.client.ISearchSession
        public List<IndexData> search(String str, int i, int i2) {
            return null;
        }

        @Override // com.huawei.nb.searchmanager.client.ISearchSession
        public List<IndexData> searchLarge(String str, int i, int i2, SharedMemory sharedMemory) {
            return null;
        }

        @Override // com.huawei.nb.searchmanager.client.ISearchSession
        public List<IndexData> searchLargeWithTimeout(String str, int i, int i2, SharedMemory sharedMemory, long j) {
            return null;
        }

        @Override // com.huawei.nb.searchmanager.client.ISearchSession
        public List<IndexData> searchWithTimeout(String str, int i, int i2, long j) {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ISearchSession {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static class Proxy implements ISearchSession {
            public static ISearchSession sDefaultImpl;
            public IBinder mRemote;

            public String getInterfaceDescriptor() {
                return "com.huawei.nb.searchmanager.client.ISearchSession";
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.huawei.nb.searchmanager.client.ISearchSession
            public int getSearchHitCount(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.nb.searchmanager.client.ISearchSession");
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSearchHitCount(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.nb.searchmanager.client.ISearchSession
            public int getSearchHitCountWithTimeout(String str, long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.nb.searchmanager.client.ISearchSession");
                    parcelObtain.writeString(str);
                    parcelObtain.writeLong(j);
                    if (!this.mRemote.transact(9, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSearchHitCountWithTimeout(str, j);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.nb.searchmanager.client.ISearchSession
            public List<String> getTopFieldValues(String str, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.nb.searchmanager.client.ISearchSession");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getTopFieldValues(str, i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArrayList();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.nb.searchmanager.client.ISearchSession
            public List<Recommendation> groupSearch(String str, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.nb.searchmanager.client.ISearchSession");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().groupSearch(str, i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(Recommendation.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.nb.searchmanager.client.ISearchSession
            public Map coverSearch(String str, List<String> list, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.nb.searchmanager.client.ISearchSession");
                    parcelObtain.writeString(str);
                    parcelObtain.writeStringList(list);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().coverSearch(str, list, i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readHashMap(getClass().getClassLoader());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.nb.searchmanager.client.ISearchSession
            public List<String> getTopFieldValuesWithTimeout(String str, int i, long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.nb.searchmanager.client.ISearchSession");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j);
                    if (!this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getTopFieldValuesWithTimeout(str, i, j);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArrayList();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.nb.searchmanager.client.ISearchSession
            public List<Recommendation> groupSearchWithTimeout(String str, int i, long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.nb.searchmanager.client.ISearchSession");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j);
                    if (!this.mRemote.transact(11, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().groupSearchWithTimeout(str, i, j);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(Recommendation.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.nb.searchmanager.client.ISearchSession
            public List<Recommendation> groupTimeline(String str, String str2, Token token) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.nb.searchmanager.client.ISearchSession");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (token != null) {
                        parcelObtain.writeInt(1);
                        token.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().groupTimeline(str, str2, token);
                    }
                    parcelObtain2.readException();
                    ArrayList arrayListCreateTypedArrayList = parcelObtain2.createTypedArrayList(Recommendation.CREATOR);
                    if (parcelObtain2.readInt() != 0) {
                        token.readFromParcel(parcelObtain2);
                    }
                    return arrayListCreateTypedArrayList;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.nb.searchmanager.client.ISearchSession
            public List<IndexData> search(String str, int i, int i2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.nb.searchmanager.client.ISearchSession");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().search(str, i, i2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(IndexData.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.nb.searchmanager.client.ISearchSession
            public Map coverSearchWithTimeout(String str, List<String> list, int i, long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.nb.searchmanager.client.ISearchSession");
                    parcelObtain.writeString(str);
                    parcelObtain.writeStringList(list);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j);
                    if (!this.mRemote.transact(13, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().coverSearchWithTimeout(str, list, i, j);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readHashMap(getClass().getClassLoader());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.nb.searchmanager.client.ISearchSession
            public List<Recommendation> coverSearchWithTopDoc(String str, List<String> list, int i, int i2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.nb.searchmanager.client.ISearchSession");
                    parcelObtain.writeString(str);
                    parcelObtain.writeStringList(list);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (!this.mRemote.transact(15, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().coverSearchWithTopDoc(str, list, i, i2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(Recommendation.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.nb.searchmanager.client.ISearchSession
            public List<Recommendation> groupTimelineWithTimeout(String str, String str2, Token token, long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.nb.searchmanager.client.ISearchSession");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (token != null) {
                        parcelObtain.writeInt(1);
                        token.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeLong(j);
                    if (!this.mRemote.transact(12, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().groupTimelineWithTimeout(str, str2, token, j);
                    }
                    parcelObtain2.readException();
                    ArrayList arrayListCreateTypedArrayList = parcelObtain2.createTypedArrayList(Recommendation.CREATOR);
                    if (parcelObtain2.readInt() != 0) {
                        token.readFromParcel(parcelObtain2);
                    }
                    return arrayListCreateTypedArrayList;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.nb.searchmanager.client.ISearchSession
            public List<IndexData> searchLarge(String str, int i, int i2, SharedMemory sharedMemory) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.nb.searchmanager.client.ISearchSession");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (sharedMemory != null) {
                        parcelObtain.writeInt(1);
                        sharedMemory.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().searchLarge(str, i, i2, sharedMemory);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(IndexData.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.nb.searchmanager.client.ISearchSession
            public List<IndexData> searchWithTimeout(String str, int i, int i2, long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.nb.searchmanager.client.ISearchSession");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeLong(j);
                    if (!this.mRemote.transact(10, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().searchWithTimeout(str, i, i2, j);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(IndexData.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.nb.searchmanager.client.ISearchSession
            public List<IndexData> searchLargeWithTimeout(String str, int i, int i2, SharedMemory sharedMemory, long j) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.nb.searchmanager.client.ISearchSession");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (sharedMemory != null) {
                        parcelObtain.writeInt(1);
                        sharedMemory.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeLong(j);
                    try {
                        if (!this.mRemote.transact(14, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                            List<IndexData> listSearchLargeWithTimeout = Stub.getDefaultImpl().searchLargeWithTimeout(str, i, i2, sharedMemory, j);
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                            return listSearchLargeWithTimeout;
                        }
                        parcelObtain2.readException();
                        ArrayList arrayListCreateTypedArrayList = parcelObtain2.createTypedArrayList(IndexData.CREATOR);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return arrayListCreateTypedArrayList;
                    } catch (Throwable th) {
                        th = th;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }

        public static ISearchSession getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public Stub() {
            attachInterface(this, "com.huawei.nb.searchmanager.client.ISearchSession");
        }

        public static ISearchSession asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.huawei.nb.searchmanager.client.ISearchSession");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ISearchSession)) {
                return (ISearchSession) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        public static boolean setDefaultImpl(ISearchSession iSearchSession) {
            if (Proxy.sDefaultImpl == null) {
                if (iSearchSession != null) {
                    Proxy.sDefaultImpl = iSearchSession;
                    return true;
                }
                return false;
            }
            throw new IllegalStateException("setDefaultImpl() called twice");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1598968902) {
                Token tokenCreateFromParcel = null;
                SharedMemory sharedMemory = null;
                Token tokenCreateFromParcel2 = null;
                SharedMemory sharedMemory2 = null;
                switch (i) {
                    case 1:
                        parcel.enforceInterface("com.huawei.nb.searchmanager.client.ISearchSession");
                        List<String> topFieldValues = getTopFieldValues(parcel.readString(), parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeStringList(topFieldValues);
                        return true;
                    case 2:
                        parcel.enforceInterface("com.huawei.nb.searchmanager.client.ISearchSession");
                        int searchHitCount = getSearchHitCount(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(searchHitCount);
                        return true;
                    case 3:
                        parcel.enforceInterface("com.huawei.nb.searchmanager.client.ISearchSession");
                        List<IndexData> listSearch = search(parcel.readString(), parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeTypedList(listSearch);
                        return true;
                    case 4:
                        parcel.enforceInterface("com.huawei.nb.searchmanager.client.ISearchSession");
                        List<Recommendation> listGroupSearch = groupSearch(parcel.readString(), parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeTypedList(listGroupSearch);
                        return true;
                    case 5:
                        parcel.enforceInterface("com.huawei.nb.searchmanager.client.ISearchSession");
                        String string = parcel.readString();
                        String string2 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            tokenCreateFromParcel = Token.CREATOR.createFromParcel(parcel);
                        }
                        List<Recommendation> listGroupTimeline = groupTimeline(string, string2, tokenCreateFromParcel);
                        parcel2.writeNoException();
                        parcel2.writeTypedList(listGroupTimeline);
                        if (tokenCreateFromParcel != null) {
                            parcel2.writeInt(1);
                            tokenCreateFromParcel.writeToParcel(parcel2, 1);
                            return true;
                        }
                        parcel2.writeInt(0);
                        return true;
                    case 6:
                        parcel.enforceInterface("com.huawei.nb.searchmanager.client.ISearchSession");
                        Map mapCoverSearch = coverSearch(parcel.readString(), parcel.createStringArrayList(), parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeMap(mapCoverSearch);
                        return true;
                    case 7:
                        parcel.enforceInterface("com.huawei.nb.searchmanager.client.ISearchSession");
                        String string3 = parcel.readString();
                        int i3 = parcel.readInt();
                        int i4 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            sharedMemory2 = (SharedMemory) SharedMemory.CREATOR.createFromParcel(parcel);
                        }
                        List<IndexData> listSearchLarge = searchLarge(string3, i3, i4, sharedMemory2);
                        parcel2.writeNoException();
                        parcel2.writeTypedList(listSearchLarge);
                        return true;
                    case 8:
                        parcel.enforceInterface("com.huawei.nb.searchmanager.client.ISearchSession");
                        List<String> topFieldValuesWithTimeout = getTopFieldValuesWithTimeout(parcel.readString(), parcel.readInt(), parcel.readLong());
                        parcel2.writeNoException();
                        parcel2.writeStringList(topFieldValuesWithTimeout);
                        return true;
                    case 9:
                        parcel.enforceInterface("com.huawei.nb.searchmanager.client.ISearchSession");
                        int searchHitCountWithTimeout = getSearchHitCountWithTimeout(parcel.readString(), parcel.readLong());
                        parcel2.writeNoException();
                        parcel2.writeInt(searchHitCountWithTimeout);
                        return true;
                    case 10:
                        parcel.enforceInterface("com.huawei.nb.searchmanager.client.ISearchSession");
                        List<IndexData> listSearchWithTimeout = searchWithTimeout(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readLong());
                        parcel2.writeNoException();
                        parcel2.writeTypedList(listSearchWithTimeout);
                        return true;
                    case 11:
                        parcel.enforceInterface("com.huawei.nb.searchmanager.client.ISearchSession");
                        List<Recommendation> listGroupSearchWithTimeout = groupSearchWithTimeout(parcel.readString(), parcel.readInt(), parcel.readLong());
                        parcel2.writeNoException();
                        parcel2.writeTypedList(listGroupSearchWithTimeout);
                        return true;
                    case 12:
                        parcel.enforceInterface("com.huawei.nb.searchmanager.client.ISearchSession");
                        String string4 = parcel.readString();
                        String string5 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            tokenCreateFromParcel2 = Token.CREATOR.createFromParcel(parcel);
                        }
                        Token token = tokenCreateFromParcel2;
                        List<Recommendation> listGroupTimelineWithTimeout = groupTimelineWithTimeout(string4, string5, token, parcel.readLong());
                        parcel2.writeNoException();
                        parcel2.writeTypedList(listGroupTimelineWithTimeout);
                        if (token != null) {
                            parcel2.writeInt(1);
                            token.writeToParcel(parcel2, 1);
                            return true;
                        }
                        parcel2.writeInt(0);
                        return true;
                    case 13:
                        parcel.enforceInterface("com.huawei.nb.searchmanager.client.ISearchSession");
                        Map mapCoverSearchWithTimeout = coverSearchWithTimeout(parcel.readString(), parcel.createStringArrayList(), parcel.readInt(), parcel.readLong());
                        parcel2.writeNoException();
                        parcel2.writeMap(mapCoverSearchWithTimeout);
                        return true;
                    case 14:
                        parcel.enforceInterface("com.huawei.nb.searchmanager.client.ISearchSession");
                        String string6 = parcel.readString();
                        int i5 = parcel.readInt();
                        int i6 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            sharedMemory = (SharedMemory) SharedMemory.CREATOR.createFromParcel(parcel);
                        }
                        List<IndexData> listSearchLargeWithTimeout = searchLargeWithTimeout(string6, i5, i6, sharedMemory, parcel.readLong());
                        parcel2.writeNoException();
                        parcel2.writeTypedList(listSearchLargeWithTimeout);
                        return true;
                    case 15:
                        parcel.enforceInterface("com.huawei.nb.searchmanager.client.ISearchSession");
                        List<Recommendation> listCoverSearchWithTopDoc = coverSearchWithTopDoc(parcel.readString(), parcel.createStringArrayList(), parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeTypedList(listCoverSearchWithTopDoc);
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
            }
            parcel2.writeString("com.huawei.nb.searchmanager.client.ISearchSession");
            return true;
        }
    }

    Map coverSearch(String str, List<String> list, int i);

    Map coverSearchWithTimeout(String str, List<String> list, int i, long j);

    List<Recommendation> coverSearchWithTopDoc(String str, List<String> list, int i, int i2);

    int getSearchHitCount(String str);

    int getSearchHitCountWithTimeout(String str, long j);

    List<String> getTopFieldValues(String str, int i);

    List<String> getTopFieldValuesWithTimeout(String str, int i, long j);

    List<Recommendation> groupSearch(String str, int i);

    List<Recommendation> groupSearchWithTimeout(String str, int i, long j);

    List<Recommendation> groupTimeline(String str, String str2, Token token);

    List<Recommendation> groupTimelineWithTimeout(String str, String str2, Token token, long j);

    List<IndexData> search(String str, int i, int i2);

    List<IndexData> searchLarge(String str, int i, int i2, SharedMemory sharedMemory);

    List<IndexData> searchLargeWithTimeout(String str, int i, int i2, SharedMemory sharedMemory, long j);

    List<IndexData> searchWithTimeout(String str, int i, int i2, long j);
}
